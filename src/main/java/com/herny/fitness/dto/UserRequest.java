package com.herny.fitness.dto;

import com.herny.fitness.model.UserRole;
import lombok.Data;
import lombok.NonNull;

@Data
public class UserRequest {

    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private UserRole role;


}
