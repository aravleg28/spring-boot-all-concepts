package com.demo.service;

import com.demo.entity.User;
import com.demo.repo.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepo repo;

    public UserService(UserRepo repo) {
        this.repo = repo;
    } // DI

    public User save(String name) {
        User user = new User();
        user.setName(name);
        return repo.save(user);
    }
}
