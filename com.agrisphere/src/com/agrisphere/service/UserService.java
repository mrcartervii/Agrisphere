package com.agrisphere.service;

import com.agrisphere.model.*;
import com.agrisphere.repository.*;
import org.mindrot.jbcrypt.BCrypt;
import java.time.LocalDateTime;
import java.util.*;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(User user, String password) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        user.setPasswordHash(BCrypt.hashpw(password, BCrypt.gensalt()));
        user.setStatus(UserStatus.PENDING);
        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public User authenticate(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!BCrypt.checkpw(password, user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        return user;
    }

    public User updateProfile(Long userId, User updatedData) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (updatedData.getFirstName() != null) user.setFirstName(updatedData.getFirstName());
        if (updatedData.getLastName() != null) user.setLastName(updatedData.getLastName());
        if (updatedData.getPhone() != null) user.setPhone(updatedData.getPhone());
        if (updatedData.getCompanyName() != null) user.setCompanyName(updatedData.getCompanyName());
        if (updatedData.getAddress() != null) user.setAddress(updatedData.getAddress());
        if (updatedData.getCountry() != null) user.setCountry(updatedData.getCountry());
        if (updatedData.getPreferredLanguage() != null) user.setPreferredLanguage(updatedData.getPreferredLanguage());

        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    public User verifyEmail(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setEmailVerified(true);
        user.setStatus(UserStatus.ACTIVE);
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    public List<User> getAllFarmers() {
        return userRepository.findByRole(UserRole.FARMER);
    }

    public List<User> getAllBuyers() {
        return userRepository.findByRole(UserRole.BUYER);
    }

    public Optional<User> getUser(Long userId) {
        return userRepository.findById(userId);
    }
}
