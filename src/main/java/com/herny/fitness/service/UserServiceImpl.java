package com.herny.fitness.service;

import com.herny.fitness.dto.LonginRequest;
import com.herny.fitness.dto.UserRequest;
import com.herny.fitness.dto.UserResponse;
import com.herny.fitness.model.User;
import com.herny.fitness.model.UserRole;
import com.herny.fitness.repository.UserRepository;
import lombok.Builder;
import lombok.Data;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Builder
@Service
public class UserServiceImpl implements UserService{

    @Autowired

    private UserRepository userRepository;
    @Autowired
    private ModelMapper modelMapper;


    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserResponse register(UserRequest request){
        UserRole role= request.getRole() !=null ? request.getRole()
                :UserRole.USER;
        User user=User.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .userRole(role)
                .build();

        User save = userRepository.save(user);
        return mapToResponse(save);

    }

    @Override
    public void saveUser(UserRequest userRequest) {
    User user= modelMapper.map(userRequest, User.class);
    userRepository.save(user);
    }

    @Override
    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }




    @Override
    public List<UserResponse> getAllUser() {
        List<User> userList = userRepository.findAll();
        return userList.stream().map(user->modelMapper.map(user, UserResponse.class)).toList();
    }

    @Override
    public UserResponse getUserById(String id) {
        User byId = userRepository.findById(id).orElse(null);

        return modelMapper.map(byId, UserResponse.class);
    }


    public UserResponse mapToResponse(User savedUser){
        UserResponse response= new UserResponse();
        response.setId(savedUser.getId());
        response.setEmail(savedUser.getEmail());
        response.setPassword(savedUser.getPassword());
        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setCreatedAt(savedUser.getCreatedAt());
        response.setUpdatedAt(savedUser.getUpdatedAt());
     return response;
    }

    public User authenticate(LonginRequest longinRequest) {


        User user = userRepository.findByEmail(longinRequest.getEmail());
        if (user == null) throw new RuntimeException("Invalid Credentials.");
        if (!passwordEncoder.matches(longinRequest.getPassword(), user.getPassword())) {
             throw new RuntimeException("Invalid credentials.");
        }
        return user;
    }
}
