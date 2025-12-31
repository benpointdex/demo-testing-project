package com.herny.fitness.controller;

import com.herny.fitness.dto.LoginResponse;
import com.herny.fitness.dto.LonginRequest;
import com.herny.fitness.Security.JwtUtils;
import com.herny.fitness.dto.UserRequest;
import com.herny.fitness.dto.UserResponse;
import com.herny.fitness.model.User;
import com.herny.fitness.repository.UserRepository;
import com.herny.fitness.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("/api")
@RestController
public class HelloController {

    @Autowired
    private UserServiceImpl userService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest userRequest){
        return ResponseEntity.ok(userService.register(userRequest));
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LonginRequest longinRequest) {


        try {

            User user = userService.authenticate(longinRequest);
            String token = jwtUtils.generateToken(user.getId(), user.getUserRole().name());
            return ResponseEntity.ok(new LoginResponse(token, userService.mapToResponse(user)));


        } catch (AuthenticationException e) {
            e.printStackTrace();
            return ResponseEntity.status(401).build();
        }

    }
}





