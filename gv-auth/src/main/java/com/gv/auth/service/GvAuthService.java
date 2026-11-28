package com.gv.auth.service;

import com.gv.auth.entity.GvUser;
import com.gv.auth.repository.GvUserRepository;
import com.gv.auth.security.GvJwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.Optional;

@Service
public class GvAuthService {
    @Autowired private GvUserRepository repo;
    @Autowired private PasswordEncoder encoder;
    @Autowired private GvJwtUtil jwtUtil;

    public GvUser register(GvUser user) {
        user.setPassword(encoder.encode(user.getPassword()));
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("GUEST");
        }
        return repo.save(user);
    }

    public String login(String username, String password) {
        Optional<GvUser> opt = repo.findByUsername(username);
        if (opt.isEmpty()) throw new RuntimeException("User not found");
        GvUser user = opt.get();
        if (!encoder.matches(password, user.getPassword()))
            throw new RuntimeException("Invalid credentials");
        return jwtUtil.generateToken(user.getUsername(), user.getRole());
    }

    public Map<String, Object> validate(String token) {
        var claims = jwtUtil.validateAndExtract(token);
        return Map.of(
                "username", claims.getSubject(),
                "role", claims.get("role")
        );
    }
}