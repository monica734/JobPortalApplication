package com.jobApplication.jobportal.Service;

import com.jobApplication.jobportal.Entity.user;
import com.jobApplication.jobportal.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register logic
    public user register(user user) {
        return userRepository.save(user);
    }

    // Login logic
    public user login(String email, String password) {
        Optional<user> user = userRepository.findByEmail(email);

        if (user.isPresent() && user.get().getPassword().equals(password)) {
            return user.get();
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }
}