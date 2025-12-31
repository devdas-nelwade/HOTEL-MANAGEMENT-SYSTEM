package com.ey.user_service.controller;

import com.ey.user_service.dto.AuthResponseDTO;
import com.ey.user_service.dto.UserDto;
import com.ey.user_service.entity.User;
import com.ey.user_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserContrlloer {

    @Autowired
    UserService userService;


    @PostMapping("/register")
    public String registerUser( @RequestBody User user){
        userService.registerUser(user);
        return "user registerd sucessfully";

    }

    @GetMapping("getUser/{userId}")
     UserDto getUser(@PathVariable Integer userId){
        UserDto userDto = userService.getUserById(userId);
        return userDto;
    }

    @GetMapping("/getAllUsers")
    public List<User> getAllUsers(){
        List<User> users = userService.getAllUsers();
        return users;
    }

    @DeleteMapping("/deleteUser/{userId}")
    public String deleteUser(@PathVariable  Integer userId){
        userService.deleteUser(userId);
        return "user deleted sucessfully";
    }

    @PutMapping("updateUser/{userId}")
    public User updateUser(@RequestBody User user,@PathVariable Integer userId){
        User updatedUser = userService.updateUser(userId,user);
        return updatedUser;
    }

    @GetMapping("getByName/{userName}")
    public AuthResponseDTO getByName(@PathVariable String userName){
        AuthResponseDTO authResponseDTO = userService.getByUserName(userName);

        return authResponseDTO;
    }

}
