package com.java.myapp.controller;

import com.java.myapp.dto.UserRequest;
import com.java.myapp.dto.UserResponse;
import com.java.myapp.entity.User;
import com.java.myapp.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

//    Constructor
    public UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping
   public UserResponse createUser(@RequestBody UserRequest request){
        return userService.createUser(request);
   }

   @GetMapping
   public List<User> getAllUsers(){
        return userService.getAllUsers();
   }

   @GetMapping("/{id}")
   public UserResponse getUserById(@PathVariable Long id){
        return userService.getUserById(id);

   }




}
