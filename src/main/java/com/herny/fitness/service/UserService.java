package com.herny.fitness.service;

import com.herny.fitness.dto.UserRequest;
import com.herny.fitness.dto.UserResponse;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface UserService {

    void saveUser(UserRequest userRequest);

    void deleteUser(String id);



    List<UserResponse> getAllUser();
    UserResponse getUserById(String id);


}
