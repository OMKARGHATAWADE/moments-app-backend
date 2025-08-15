package com.moments.Service;

import com.moments.Model.UserModel;
import com.moments.Repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    // Constructor injection
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register user method
    public UserModel registerUser(UserModel userModel) {
        if (userRepository.findByEmail(userModel.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        userModel.setPassword(passwordEncoder.encode(userModel.getPassword()));
        UserModel savedUser = userRepository.save(userModel);
        return savedUser;
    }

    public boolean validateUser(String email, String password) {
        Optional<UserModel> user = userRepository.findByEmail(email);
        if(user.isEmpty()) {
            return false;
        }

        UserModel userModel = user.get();
        return passwordEncoder.matches(password, userModel.getPassword());
    }

}
