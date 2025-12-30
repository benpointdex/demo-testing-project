package com.herny.fitness.controller;

import com.herny.fitness.LonginRequest;
import com.herny.fitness.Security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private AuthenticationManager authenticationManager;
@Autowired
private JwtUtils jwtUtils;
        @PostMapping("/jwt")
    public String login(@RequestBody LonginRequest longinRequest){
            Authentication authentication;

            try {
             authentication=authenticationManager.authenticate(
                     new UsernamePasswordAuthenticationToken(
                             longinRequest.getUserName(),
                             longinRequest.getPassword()
                     )
             );
            } catch (AuthenticationException e){
                e.printStackTrace();
                return "Could not authenticate";
            }

            SecurityContextHolder.getContext().setAuthentication(authentication);


            UserDetails userDatails = (UserDetails) authentication.getPrincipal();
            String tokenFromUsername = jwtUtils.generateTokenFromUsername(userDatails);
            return tokenFromUsername;
        }
        }





