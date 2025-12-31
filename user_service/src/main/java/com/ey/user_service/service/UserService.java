package com.ey.user_service.service;

import com.ey.user_service.dto.AuthResponseDTO;
import com.ey.user_service.dto.UserDto;
import com.ey.user_service.entity.User;

import java.util.List;

public interface UserService {

//    public void saveUser(User user);
    public void registerUser(User user);
    public UserDto getUserById(Integer userId);
    public List<User> getAllUsers();
    public void deleteUser(Integer userId);
    public User updateUser(Integer userId, User user);
    public AuthResponseDTO getByUserName(String userName);

}
