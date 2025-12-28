package com.herny.fitness.controller;

import com.herny.fitness.dto.UserRequest;
import com.herny.fitness.dto.UserResponse;
import com.herny.fitness.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/login")
public class AuthController {

    @Autowired
    private UserServiceImpl userService;



    @PostMapping("/user")
    void createUser(@RequestBody UserRequest userRequest){
        userService.saveUser(userRequest);
    }
    @DeleteMapping("/user/{id}")

    void deleteUserById(@PathVariable String id){
        userService.deleteUser(id);

    }

    @GetMapping("/user")
    List<UserResponse> getAllUser(){
        List<UserResponse> allUser = userService.getAllUser();
        return allUser;
    }

    @GetMapping("/user/{id}")
    UserResponse getById(@PathVariable String id){
        UserResponse userById = userService.getUserById(id);
        return userById;
    }




}
