package com.readwiseai.api;

import com.readwiseai.data.UserRepository;
import com.readwiseai.model.AppUser;
import com.readwiseai.model.Role;
import com.readwiseai.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthController(UserRepository users, PasswordEncoder encoder, JwtService jwt) {
        this.users = users; this.encoder = encoder; this.jwt = jwt;
    }

    public record RegisterRequest(String name, String email, String password, Role role, Integer age) {}
    public record LoginRequest(String email, String password) {}

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (request == null || blank(request.name()) || blank(request.email()) || blank(request.password()))
            return ResponseEntity.badRequest().body(Map.of("message", "Name, email and password are required"));
        if (request.password().length() < 6)
            return ResponseEntity.badRequest().body(Map.of("message", "Password must contain at least 6 characters"));
        String email = request.email().trim().toLowerCase();
        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))
            return ResponseEntity.badRequest().body(Map.of("message", "Enter a valid email address"));
        Role role = request.role() == null ? Role.STUDENT : request.role();
        if (role == Role.STUDENT && (request.age() == null || request.age() < 3 || request.age() > 100))
            return ResponseEntity.badRequest().body(Map.of("message", "Student age must be between 3 and 100"));
        if (users.findByEmail(email).isPresent())
            return ResponseEntity.badRequest().body(Map.of("message", "Email already registered"));
        AppUser user = users.save(new AppUser(request.name().trim(), email, encoder.encode(request.password()), role, role == Role.STUDENT ? request.age() : null));
        return ResponseEntity.ok(Map.of("token", jwt.generate(user.getEmail(), user.getRole().name()), "name", user.getName(), "role", user.getRole().name(), "email", user.getEmail()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if (request == null || blank(request.email()) || blank(request.password()))
            return ResponseEntity.badRequest().body(Map.of("message", "Email and password are required"));
        String email = request.email().trim().toLowerCase();
        AppUser user = users.findByEmail(email).orElse(null);
        if (user == null || !encoder.matches(request.password(), user.getPassword()))
            return ResponseEntity.status(401).body(Map.of("message", "Invalid email or password"));
        return ResponseEntity.ok(Map.of("token", jwt.generate(user.getEmail(), user.getRole().name()), "name", user.getName(), "role", user.getRole().name(), "email", user.getEmail()));
    }

    private boolean blank(String value) { return value == null || value.isBlank(); }
}
