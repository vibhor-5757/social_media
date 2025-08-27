package com.vibhor.RestApi.RestApi.Controllers;

import com.vibhor.RestApi.RestApi.Models.User;
import org.springframework.web.bind.annotation.*;
import com.vibhor.RestApi.RestApi.Services.UserService;

import java.util.List;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("users/{id}")
    public User getUser(@PathVariable int id){
        return userService.findUserById(id);
    }

//    @PostMapping("users")
//    public User postUser(@RequestBody User user){
//        return userService.save(user);
//    }

    @DeleteMapping("users/{id}")
    public void deleteUser(@PathVariable int id){
        userService.deleteById(id);
    }

    @PutMapping("users/{id}")
    public User updateUser(@PathVariable int id, @RequestBody User user){
        userService.updateById(id, user);
        return user;
    }
}
