package com.belajar.kyc_service.service;

import org.springframework.stereotype.Service;

import com.belajar.kyc_service.dto.CreateUserRequest;
import com.belajar.kyc_service.entity.User;
import com.belajar.kyc_service.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User create(CreateUserRequest req) {
        userRepository.findByEmail(req.email()).ifPresent(u -> {
            throw new IllegalStateException("Email already exists");
        });

        User user = new User();
        user.setFullName(req.fullName());
        user.setEmail(req.email());
        return userRepository.save(user);
    }
}
