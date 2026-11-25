package com.project.ServiceHub.demo.service;

import com.project.ServiceHub.demo.entity.User;

import java.util.Optional;

public interface UserService {

    User registerUser(String userName, String email, String password);

    User findById(long id);

    Optional<User> findByEmail(String email);

    String deleteById(long id);

}
