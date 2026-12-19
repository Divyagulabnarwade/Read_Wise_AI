package com.readwiseai.api;

import com.readwiseai.data.AttemptRepository;
import com.readwiseai.data.FeedbackRepository;
import com.readwiseai.data.PassageRepository;
import com.readwiseai.data.UserRepository;
import com.readwiseai.data.ParentChildLinkRepository;
import com.readwiseai.model.AppUser;
import com.readwiseai.model.Passage;
import com.readwiseai.model.ReadingAttempt;
import com.readwiseai.model.Role;
import com.readwiseai.model.TeacherFeedback;
import com.readwiseai.model.ParentChildLink;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final UserRepository users;
    private final PassageRepository passages;
    private final AttemptRepository attempts;
    private final FeedbackRepository feedback;
    private final ParentChildLinkRepository links;

    public ApiController(UserRepository users, PassageRepository passages, AttemptRepository attempts, FeedbackRepository feedback, ParentChildLinkRepository links) {
        this.users = users;
        this.passages = passages;
        this.attempts = attempts;
        this.feedback = feedback;
        this.links = links;
    }

    private AppUser currentUser(Authentication auth) {
        return users.findByEmail(auth.getName()).orElseThrow();
    }

    private void requireRole(AppUser user, Role role) {
        if (user.getRole() != role) throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN, role + " access only");
    }

    @GetMapping("/me")
    public Map<String, Object> me(Authentication auth) {
        AppUser user = currentUser(auth);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("id", user.getId()); result.put("name", user.getName()); result.put("email", user.getEmail());
        result.put("role", user.getRole().name()); result.put("age", user.getAge() == null ? 0 : user.getAge());
        return result;
    }

    @GetMapping("/passages")
    public List<Map<String, Object>> list(@RequestParam(required = false) String language, @RequestParam(required = false) String ageBand) {
        return passages.findAll().stream()
                .filter(p -> language == null || language.equalsIgnoreCase(p.getLanguage()))
                .filter(p -> ageBand == null || ageBand.equals(p.getAgeBand()))
                .map(this::passageMap).toList();
    }

    private Map<String, Object> passageMap(Passage p) {
        return Map.of("id", p.getId(), "title", p.getTitle(), "language", p.getLanguage(), "ageBand", p.getAgeBand(), "difficulty", p.getDifficulty(), "content", p.getContent());
    }

    private List<String> badgesForScore(double score) {
        List<String> badges = new ArrayList<>();
        if (score >= 60) badges.add("Getting Started");
        if (score >= 75) badges.add("Growing Reader");
        if (score >= 90) badges.add("Skilled Reader");
        if (score >= 100) badges.add("Excellent Reader");
        return badges;
    }

    private List<Map<String, Object>> assessmentHistory(AppUser student) {
        return attempts.findByStudentIdOrderByCreatedAtDesc(student.getId()).stream().map(a -> {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", a.getId());
            row.put("passage", a.getPassage().getTitle());
            row.put("language", a.getPassage().getLanguage());
            row.put("score", a.getMatchPercent());
            row.put("matchedWords", a.getMatchedWords());
            row.put("totalWords", a.getTotalWords());
            row.put("transcript", a.getTranscript());
            Assessment detail = assess(a.getPassage().getContent(), a.getTranscript());
            row.put("wordResults", detail.wordResults());
            row.put("feedback", detail.feedback());
            row.put("createdAt", a.getCreatedAt().toString());
            return row;
        }).toList();
    }

    @PostMapping("/attempts")
    public ResponseEntity<?> submit(@RequestBody Map<String, Object> body, Authentication auth) {
        AppUser student = currentUser(auth);
        if (student.getRole() != Role.STUDENT) return ResponseEntity.status(403).body(Map.of("message", "Only students can submit reading attempts"));
        try {
            Object passageId = body.get("passageId");
            if (passageId == null) return ResponseEntity.badRequest().body(Map.of("message", "Passage is required"));
            Passage passage = passages.findById(Long.valueOf(passageId.toString())).orElseThrow();
            String transcript = Objects.toString(body.get("transcript"), "").trim();
            if (transcript.isBlank()) return ResponseEntity.badRequest().body(Map.of("message", "No speech was recognized. Please try again."));
            Assessment assessment = assess(passage.getContent(), transcript);
            int durationSeconds = Math.max(0, Integer.parseInt(Objects.toString(body.getOrDefault("durationSeconds", "0"))));
            double wordsPerMinute = durationSeconds > 0 ? Math.round((tokens(transcript).size() * 60.0 / durationSeconds) * 10.0) / 10.0 : 0.0;
            List<ReadingAttempt> previousAttempts = attempts.findByStudentIdOrderByCreatedAtDesc(student.getId());
            ReadingAttempt previousSamePassage = previousAttempts.stream().filter(a -> a.getPassage().getId().equals(passage.getId())).findFirst().orElse(null);
            ReadingAttempt saved = attempts.save(new ReadingAttempt(student, passage, transcript, assessment.accuracy(), assessment.correctWords(), assessment.totalWords()));
            Map<String, Object> result = new LinkedHashMap<>();
            Double previousScore = previousSamePassage == null ? null : previousSamePassage.getMatchPercent();
            double improvementPoints = previousScore == null ? 0 : Math.round((assessment.accuracy() - previousScore) * 10.0) / 10.0;
            result.put("id", saved.getId()); result.put("matchPercent", assessment.accuracy());
            result.put("previousScore", previousScore); result.put("improvementPoints", improvementPoints);
            result.put("isFirstAttempt", previousSamePassage == null);
            result.put("matchedWords", assessment.correctWords()); result.put("totalWords", assessment.totalWords());
            result.put("missingWords", assessment.missingWords()); result.put("extraWords", assessment.extraWords());
            result.put("substitutions", assessment.substitutions());
            result.put("wordResults", assessment.wordResults());
            result.put("durationSeconds", durationSeconds);
            result.put("wordsPerMinute", wordsPerMinute);
            result.put("feedback", assessment.feedback());
            result.put("note", "Text comparison estimates word accuracy. It does not validate pronunciation, accent or fluency.");
            return ResponseEntity.ok(result);
        } catch (NoSuchElementException | NumberFormatException ex) {
            return ResponseEntity.badRequest().body(Map.of("message", "The selected passage could not be found."));
        }
    }

    private record Assessment(double accuracy, int correctWords, int totalWords, List<String> missingWords,
                              List<String> extraWords, List<Map<String, String>> substitutions, List<Map<String, String>> wordResults, List<String> feedback) {}

    /** Ordered word alignment identifies matched, skipped and substituted passage words. */
    private Assessment assess(String original, String spoken) {
        List<String> target = tokens(original);
        List<String> heard = tokens(spoken);
        int n = target.size(), m = heard.size();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) dp[i][0] = i;
        for (int j = 0; j <= m; j++) dp[0][j] = j;
        for (int i = 1; i <= n; i++) for (int j = 1; j <= m; j++) {
            int cost = target.get(i - 1).equals(heard.get(j - 1)) ? 0 : 1;
            dp[i][j] = Math.min(Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1), dp[i - 1][j - 1] + cost);
        }
        List<String> missing = new ArrayList<>(), extra = new ArrayList<>();
        List<Map<String, String>> substitutions = new ArrayList<>();
        List<Map<String, String>> wordResults = new ArrayList<>();
        int correct = 0, i = n, j = m;
        while (i > 0 || j > 0) {
            if (i > 0 && j > 0 && target.get(i - 1).equals(heard.get(j - 1)) && dp[i][j] == dp[i - 1][j - 1]) {
                wordResults.add(Map.of("word", target.get(i - 1), "status", "correct", "heard", heard.get(j - 1)));
                correct++; i--; j--;
            } else if (i > 0 && j > 0 && dp[i][j] == dp[i - 1][j - 1] + 1) {
                substitutions.add(Map.of("expected", target.get(i - 1), "heard", heard.get(j - 1)));
                wordResults.add(Map.of("word", target.get(i - 1), "status", "changed", "heard", heard.get(j - 1)));
                i--; j--;
            } else if (i > 0 && dp[i][j] == dp[i - 1][j] + 1) {
                missing.add(target.get(i - 1));
                wordResults.add(Map.of("word", target.get(i - 1), "status", "skipped", "heard", ""));
                i--;
            } else if (j > 0) {
                extra.add(heard.get(j - 1));
                wordResults.add(Map.of("word", heard.get(j - 1), "status", "extra", "heard", heard.get(j - 1)));
                j--;
            } else break;
        }
        Collections.reverse(missing); Collections.reverse(extra); Collections.reverse(substitutions); Collections.reverse(wordResults);
        double accuracy = n == 0 ? 0 : Math.round(correct * 1000.0 / n) / 10.0;
        List<String> tips = new ArrayList<>();
        if (!missing.isEmpty()) tips.add("You skipped " + missing.size() + " word(s): " + String.join(", ", missing) + ". Read the sentence again and make sure you say every word.");
        if (!substitutions.isEmpty()) tips.add("Practise these words: you said " + substitutions.stream().map(x -> x.get("heard") + " instead of " + x.get("expected")).collect(Collectors.joining(", ")) + ".");
        if (!extra.isEmpty()) tips.add("Try not to add words that are not in the passage: " + String.join(", ", extra) + ".");
        if (accuracy < 80) tips.add("Read one sentence at a time, pause at punctuation, and repeat the passage slowly.");
        else if (accuracy < 100) tips.add("Good effort. Repeat the words marked in orange, then try the passage once more.");
        else tips.add("Excellent word match. Keep practising with a steady, comfortable pace.");
        return new Assessment(accuracy, correct, n, missing, extra, substitutions, wordResults, tips);
    }

    private List<String> tokens(String text) {
        String cleaned = text.toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N}]+", " ").trim();
        return cleaned.isEmpty() ? new ArrayList<>() : new ArrayList<>(Arrays.asList(cleaned.split("\\s+")));
    }

    @GetMapping("/attempts/me")
    public List<Map<String, Object>> mine(Authentication auth) {
        AppUser student = currentUser(auth);
        requireRole(student, Role.STUDENT);
        return attempts.findByStudentIdOrderByCreatedAtDesc(student.getId()).stream().map(x -> {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", x.getId()); row.put("passageId", x.getPassage().getId()); row.put("passage", x.getPassage().getTitle()); row.put("language", x.getPassage().getLanguage());
            row.put("matchPercent", x.getMatchPercent()); row.put("matchedWords", x.getMatchedWords()); row.put("totalWords", x.getTotalWords());
            row.put("transcript", x.getTranscript()); row.put("createdAt", x.getCreatedAt().toString());
            return row;
        }).toList();
    }

    @GetMapping("/teacher/students")
    public ResponseEntity<?> teacherStudents(Authentication auth) {
        AppUser teacher = currentUser(auth);
        if (teacher.getRole() != Role.TEACHER) return ResponseEntity.status(403).body(Map.of("message", "Teacher access only"));
        List<Map<String, Object>> result = users.findAll().stream().filter(u -> u.getRole() == Role.STUDENT).map(student -> {
            List<ReadingAttempt> history = attempts.findByStudentIdOrderByCreatedAtDesc(student.getId());
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", student.getId()); row.put("name", student.getName()); row.put("email", student.getEmail());
            row.put("age", student.getAge() == null ? 0 : student.getAge()); row.put("attempts", history.size());
            row.put("latestScore", history.isEmpty() ? 0 : history.get(0).getMatchPercent());
            row.put("latestPassage", history.isEmpty() ? "No practice yet" : history.get(0).getPassage().getTitle());
            row.put("assessments", assessmentHistory(student));
            row.put("badges", badgesForScore(history.stream().mapToDouble(ReadingAttempt::getMatchPercent).max().orElse(0)));
            return row;
        }).toList();
        return ResponseEntity.ok(result);
    }

    @PostMapping("/teacher/feedback")
    public ResponseEntity<?> addFeedback(@RequestBody Map<String, Object> body, Authentication auth) {
        AppUser teacher = currentUser(auth);
        if (teacher.getRole() != Role.TEACHER) return ResponseEntity.status(403).body(Map.of("message", "Teacher access only"));
        try {
            AppUser student = users.findById(Long.valueOf(body.get("studentId").toString())).orElseThrow();
            if (student.getRole() != Role.STUDENT) return ResponseEntity.badRequest().body(Map.of("message", "Feedback can only be given to a student"));
            String comment = Objects.toString(body.get("comment"), "").trim();
            if (comment.isBlank()) return ResponseEntity.badRequest().body(Map.of("message", "Feedback cannot be empty"));
            TeacherFeedback saved = feedback.save(new TeacherFeedback(teacher, student, comment));
            return ResponseEntity.ok(Map.of("id", saved.getId(), "message", "Feedback saved"));
        } catch (Exception ex) { return ResponseEntity.badRequest().body(Map.of("message", "Could not save feedback. Check the selected student.")); }
    }

    @GetMapping("/teacher/feedback")
    public ResponseEntity<?> teacherFeedback(Authentication auth) {
        AppUser teacher = currentUser(auth);
        if (teacher.getRole() != Role.TEACHER) return ResponseEntity.status(403).body(Map.of("message", "Teacher access only"));
        return ResponseEntity.ok(feedback.findAll().stream().filter(f -> f.getTeacher().getId().equals(teacher.getId())).map(f ->
                Map.of("student", f.getStudent().getName(), "comment", f.getComment(), "createdAt", f.getCreatedAt().toString())).toList());
    }

    @GetMapping("/feedback/me")
    public ResponseEntity<?> myFeedback(Authentication auth) {
        AppUser student = currentUser(auth);
        if (student.getRole() != Role.STUDENT) return ResponseEntity.status(403).body(Map.of("message", "Student access only"));
        return ResponseEntity.ok(feedback.findByStudentIdOrderByCreatedAtDesc(student.getId()).stream().map(f ->
                Map.of("teacher", f.getTeacher().getName(), "comment", f.getComment(), "createdAt", f.getCreatedAt().toString())).toList());
    }

    @PostMapping("/parent/link-request")
    public ResponseEntity<?> requestChildLink(@RequestBody Map<String, Object> body, Authentication auth) {
        AppUser parent = currentUser(auth);
        if (parent.getRole() != Role.PARENT) return ResponseEntity.status(403).body(Map.of("message", "Parent access only"));
        String email = Objects.toString(body.get("studentEmail"), "").trim().toLowerCase(Locale.ROOT);
        AppUser child = users.findByEmail(email).orElse(null);
        if (child == null || child.getRole() != Role.STUDENT) return ResponseEntity.badRequest().body(Map.of("message", "No student account found for that email."));
        if (links.existsByParentIdAndChildIdAndStatus(parent.getId(), child.getId(), "APPROVED")) return ResponseEntity.badRequest().body(Map.of("message", "This child is already linked."));
        if (links.existsByParentIdAndChildIdAndStatus(parent.getId(), child.getId(), "PENDING")) return ResponseEntity.badRequest().body(Map.of("message", "A link request is already pending."));
        links.save(new ParentChildLink(parent, child));
        return ResponseEntity.ok(Map.of("message", "Request sent. The student must approve it."));
    }

    @GetMapping("/parent/link-requests")
    public ResponseEntity<?> pendingParentRequests(Authentication auth) {
        AppUser child = currentUser(auth);
        if (child.getRole() != Role.STUDENT) return ResponseEntity.status(403).body(Map.of("message", "Student access only"));
        return ResponseEntity.ok(links.findByChildIdAndStatusOrderByCreatedAtDesc(child.getId(), "PENDING").stream().map(l -> Map.of("id", l.getId(), "parentName", l.getParent().getName(), "parentEmail", l.getParent().getEmail())).toList());
    }

    @PostMapping("/parent/link-requests/{id}/accept")
    public ResponseEntity<?> acceptParentRequest(@PathVariable Long id, Authentication auth) {
        AppUser child = currentUser(auth);
        if (child.getRole() != Role.STUDENT) return ResponseEntity.status(403).body(Map.of("message", "Student access only"));
        ParentChildLink link = links.findById(id).orElse(null);
        if (link == null || !link.getChild().getId().equals(child.getId()) || !"PENDING".equals(link.getStatus())) return ResponseEntity.badRequest().body(Map.of("message", "Request not found."));
        link.setStatus("APPROVED"); links.save(link);
        return ResponseEntity.ok(Map.of("message", "Parent link approved."));
    }

    @GetMapping("/parent/children")
    public ResponseEntity<?> children(Authentication auth) {
        AppUser parent = currentUser(auth);
        if (parent.getRole() != Role.PARENT) return ResponseEntity.status(403).body(Map.of("message", "Parent access only"));
        return ResponseEntity.ok(links.findByParentIdAndStatusOrderByCreatedAtDesc(parent.getId(), "APPROVED").stream().map(link -> {
            AppUser child = link.getChild(); List<ReadingAttempt> history = attempts.findByStudentIdOrderByCreatedAtDesc(child.getId());
            Map<String,Object> row = new LinkedHashMap<>(); row.put("id", child.getId()); row.put("name", child.getName()); row.put("email", child.getEmail());
            row.put("attempts", history.size()); row.put("latestScore", history.isEmpty()?0:history.get(0).getMatchPercent());
            row.put("assessments", assessmentHistory(child));
            row.put("badges", badgesForScore(history.stream().mapToDouble(ReadingAttempt::getMatchPercent).max().orElse(0)));
            return row;
        }).toList());
    }
}
