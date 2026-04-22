package com.jobApplication.jobportal.Contoller;


import com.jobApplication.jobportal.Entity.user;
import com.jobApplication.jobportal.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    // Register API
    @PostMapping("/register")
    public user register(@RequestBody user user) {
        return userService.register(user);
    }

    // Login API
    @PostMapping("/login")
    public user login(@RequestBody user user) {
        return userService.login(user.getEmail(), user.getPassword());
    }
}