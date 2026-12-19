# ReadWise AI – model and reading assessment notes

## What technology is used today?

This version does not contain a separately trained machine-learning model. It uses:

- Browser Web Speech API (`SpeechRecognition` / `webkitSpeechRecognition`) to turn microphone speech into a text transcript. Browser, operating-system, language and network support affect recognition quality.
- Browser Web Speech API (`speechSynthesis` / `SpeechSynthesisUtterance`) to read the selected passage aloud. The available voice depends on voices installed or exposed by the browser/device.
- A backend ordered word-alignment / edit-distance comparison to compare the recognized transcript with the passage and estimate word-match accuracy.

The score is an estimate of recognized word matching. It is not a validated pronunciation, accent, comprehension or fluency score. Speech recognition errors can affect the result, especially for regional languages and accents.

## New progress comparison

When a student submits the same passage again, the API compares the new score with the previous attempt for that same passage and returns the score change in percentage points. The first attempt is saved as the baseline.

## Audio support and rewards

- Students can play back their own microphone recording during the current browser session. The audio is held in a temporary browser object URL and is not uploaded or shared.
- If word alignment marks a passage word as `changed` or `skipped`, the student can press **Hear correct word**. Browser text-to-speech speaks the expected passage word in the selected language (subject to an appropriate voice being available on the device).
- Assessment badges are based on the best saved word-match score, not on practice count: Getting Started (60%), Growing Reader (75%), Skilled Reader (90%), and Excellent Reader (100%).
- Teacher and approved parent dashboards can view the student's assessment history, recognized transcript, scores, and earned score-based badges.

These are motivational rewards, not formal academic grades. Text-to-speech is a pronunciation aid; it is not a native-speaker recording and does not prove phoneme-level correctness.

## Teacher feedback

Teachers can submit feedback from the teacher dashboard. Students can read those comments in the Teacher feedback section of their dashboard.

## Parent-child connection

A parent sends a link request using the child's registered student email. The student must sign in and approve the request. Only approved links appear in the parent dashboard. This is a basic consent step for a project demonstration; production use with minors should add stronger identity verification and guardian-consent/privacy controls.


## Practice variety and progression
The backend seeds multiple reading passages for English, Telugu, Hindi and Urdu across the four age bands. When a student achieves 100% word-match accuracy, the assessment result offers a next-practice action that selects a different passage in the same language and age band when possible. This is passage progression based on the current word-match estimate, not a separate pronunciation model.


## Level progression
The student UI provides Easy, Medium and Hard pathways for each of the four supported languages. Each level contains three passages with four short paragraphs. Progress is tracked from saved reading assessments. A passage counts as completed when the student's best word-accuracy estimate for that passage is 100%. Medium unlocks when all Easy passages are completed; Hard unlocks when all Medium passages are completed. This is a word-match mastery rule based on browser speech recognition, not phoneme-level pronunciation verification.
