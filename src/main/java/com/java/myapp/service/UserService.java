package com.java.myapp.service;

import com.java.myapp.dto.UserRequest;
import com.java.myapp.dto.UserResponse;
import com.java.myapp.entity.User;
import com.java.myapp.exception.UserNotFoundException;
import com.java.myapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public UserResponse createUser(UserRequest request) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        return toResponse(userRepository.save(user));

    }

    private UserResponse toResponse(User user) {
        return  new UserResponse(user.getId(), user.getName(), user.getEmail());
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public UserResponse getUserById(Long id) {
        return userRepository.findById(id).map(this::toResponse)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));
    }
}
