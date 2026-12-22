package com.app.controller;

import com.app.dto.UserResponse;
import com.app.entity.User;
import com.app.repository.RolesRepository;
import com.app.repository.UsersRepository;
import com.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TestController {
    @Autowired
    private UserService userService;
    @Autowired
    private RolesRepository rolesRepository;
    @Autowired
    private UsersRepository usersRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/home")
    public String home() {
        return "Public page";
    }

    @GetMapping("/api/profile")
    public ResponseEntity<?> profile(@AuthenticationPrincipal Jwt jwt) {
        String username = jwt.getSubject();
        User user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return ResponseEntity.ok(
                new UserResponse(
                        user.getId(),user.getEmail(),user.getEmail(),user.getRoles()
                ));
    }

    @GetMapping("/api/users")
    public Page<User> users(Pageable pageable) {
        return usersRepository.findAll(pageable);
    }

    @GetMapping("/api/admin/dashboard")
    public String adminDashboard() {
        return "Welcome Admin";
    }
}
