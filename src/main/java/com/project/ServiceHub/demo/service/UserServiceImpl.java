package com.project.ServiceHub.demo.service;

import com.project.ServiceHub.demo.dao.UserRepository;
import com.project.ServiceHub.demo.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    private UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User registerUser(String userName, String email, String password) {
        User user = new User();
        user.setUserName(userName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setCreatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    @Override
    public User findById(long id) {
        Optional<User> result = userRepository.findById(id);

        User user =null;
        if(result.isPresent()){
            user = result.get();
        }else{
            throw new RuntimeException("Can't find user Id - " + id);
        }
        return user;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        Optional<User> result = userRepository.findByEmail(email);
        return  result;
    }

    @Override
    public String deleteById(long id) {
        return "in future isa";
    }
}
