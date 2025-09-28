package com.example.teacherequest.Controller;

import com.example.teacherequest.model.User;
import com.example.teacherequest.service.Service;
import com.example.teacherequest.service.implementation.Personimpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class UserController {
    @Autowired
    private Service service;
    @PostMapping( "/register")
    public User signUp(@RequestBody User user){
        return Service;
    }
}

