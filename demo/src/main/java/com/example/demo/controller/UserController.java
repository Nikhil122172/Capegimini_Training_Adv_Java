package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/user")
    public List<User> getUsers(){
        return userService.getUsersService();
    }

    @GetMapping("/user/{id}")
    public User getUserId(@PathVariable int id){
        return userService.getUserServiceId(id);
    }

    @PostMapping("/user")
    public String setUser(@RequestBody User user){
        return userService.setUserService(user);
    }

    @PutMapping("/update")
    public String updateUser(@RequestBody User user){
        return userService.updateUserService(user);
    }
    @DeleteMapping("/removeuser/{id}")
    public String deleteUserById(@PathVariable int id){
        return userService.deleteUser(id);
    }
}
