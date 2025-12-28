package com.herny.fitness.service;

import com.herny.fitness.dto.UserRequest;
import com.herny.fitness.dto.UserResponse;
import com.herny.fitness.model.User;
import com.herny.fitness.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired

    private UserRepository userRepository;
    @Autowired
    private ModelMapper modelMapper;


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


}
