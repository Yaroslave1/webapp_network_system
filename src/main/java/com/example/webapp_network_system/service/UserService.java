package com.example.webapp_network_system.service;
import com.example.webapp_network_system.entity.Role;
import com.example.webapp_network_system.entity.User;
import com.example.webapp_network_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public List<User> getUsers() {
        return userRepository.findAll();
    }
    public User getUserById (Long id) {
        return userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
    }
    public void createUser(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException("Пользователь с таким логином уже существует!");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }
    public void updateUser(User user) {
        User existingByUsername = userRepository.findByUsername(user.getUsername());
        if (existingByUsername != null && !existingByUsername.getId().equals(user.getId())) {
            throw new IllegalArgumentException("Этот логин уже занят другим пользователем!");
        }
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        else {
            User existing = getUserById(user.getId());
            user.setPassword(existing.getPassword());
        }
        userRepository.save(user);
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}
