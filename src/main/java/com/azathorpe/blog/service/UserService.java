package com.azathorpe.blog.service;

import com.azathorpe.blog.entity.User;
import com.azathorpe.blog.repository.UserRepository;

import java.util.List;

public class UserService {

    UserRepository userRepository = new UserRepository();

    public List<User> getAllUser(){
        return userRepository.findAll();
    }
}
