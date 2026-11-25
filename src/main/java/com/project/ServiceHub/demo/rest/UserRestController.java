package com.project.ServiceHub.demo.rest;

import com.project.ServiceHub.demo.entity.User;
import com.project.ServiceHub.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRestController {

    private UserService userService;

    @Autowired
    public UserRestController(UserService userService) {
        this.userService = userService;
    }

    // expose endpoint to register user
    @PostMapping("/api/auth/register")
    public User registeUser(@RequestBody User user){
        return userService.registerUser(user.getUserName(), user.getEmail(), user.getPassword());

    }

}
