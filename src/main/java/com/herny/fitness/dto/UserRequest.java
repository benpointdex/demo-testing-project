package com.herny.fitness.dto;

import lombok.Data;
import lombok.NonNull;

@Data
public class UserRequest {

    private String email;
    private String password;
    private String firstName;
    private String lastName;


}
