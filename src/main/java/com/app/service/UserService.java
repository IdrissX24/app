package com.app.service;

import com.app.dto.RegisterRequest;
import com.app.entity.Role;
import com.app.entity.User;
import com.app.repository.RolesRepository;
import com.app.repository.UsersRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private RolesRepository rolesRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public User Registration(RegisterRequest request) {
        if (usersRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (usersRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        Role role = rolesRepository.findById(request.getRole_id()).orElseThrow(() -> new IllegalArgumentException("Role not found"));
        String pass = new BCryptPasswordEncoder().encode(request.getPassword());

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(pass);
        user.getRoles().add(role);

        usersRepository.save(user);

        return user;
    }

    public User getUser(Long id) {
        return usersRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
