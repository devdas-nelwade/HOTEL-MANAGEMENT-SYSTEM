package com.ey.user_service.service;

import com.ey.user_service.dto.AuthResponseDTO;
import com.ey.user_service.dto.EmailRequestDto;
import com.ey.user_service.dto.UserDto;
import com.ey.user_service.entity.User;
import com.ey.user_service.exception.UserAlreadyExistException;
import com.ey.user_service.exception.UserNotExistException;
import com.ey.user_service.repository.UserRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private RestTemplate restTemplate;


    private final String EMAIL_SERVICE_URL = "http://localhost:8083/email/send";

    @Override
    public void registerUser(User user) {
        boolean userExistance = userRepo.existsById(user.getUserId());
        if(userExistance ){
            throw new UserAlreadyExistException("User with id "+user.getUserId()+"already exist");
        }

        User user1 = new User();
        user1.setUserId(user.getUserId());
        user1.setMobileNo(user.getMobileNo());
        user1.setEmail(user.getEmail());
        user1.setDob(user.getDob());
        user1.setAddress(user.getAddress());
        user1.setAge(user.getAge());
        user1.setGender(user.getGender());
        user1.setName(user.getName());

        user1.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepo.save(user1);

        EmailRequestDto email = new EmailRequestDto();
        email.setTo(user.getEmail());
        email.setSubject("Welcome to Hotel Booking App");
        email.setBody("Hi " + user.getName() + ",\n\nThank you for registering with us!");


        restTemplate.postForEntity(EMAIL_SERVICE_URL, email, String.class);



    }

    @Override
    public UserDto getUserById(Integer userId) {
        User existingUser = null;
        boolean userExistance = userRepo.existsById(userId);

        if(!userExistance){
            throw new UserNotExistException("user not found with id "+userId);
        }
        Optional<User> optionalUser = userRepo.findById(userId);

           existingUser = optionalUser.get();
        UserDto userDto = modelMapper.map(existingUser, UserDto.class);

        return userDto;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepo.findAll();
        if(users.isEmpty()){
            throw new UserNotExistException("user not exist in the database");
        }
        return users;
    }

    @Override
    public void deleteUser(Integer userId) {
        boolean userExistance = userRepo.existsById(userId);

        if(!userExistance){
            throw new UserNotExistException("user not found with id "+userId);
        }
        userRepo.deleteById(userId);
    }

    @Override
    public User updateUser(Integer userId, User user) {
        boolean userExistance = userRepo.existsById(userId);

        if(!userExistance){
            throw new UserNotExistException("user not found with id "+userId);
        }
        Optional<User> optionalUser = userRepo.findById(userId);
        User existingUser = optionalUser.get();

        existingUser.setName(user.getName());
        existingUser.setAge(user.getAge());
        existingUser.setEmail(user.getEmail());
        existingUser.setDob(user.getDob());
        existingUser.setMobileNo(user.getMobileNo());

        userRepo.save(existingUser);

        return existingUser;
    }

    @Override
    public AuthResponseDTO getByUserName(String userName) {
       User user = userRepo.findByName(userName);
        AuthResponseDTO authResponseDTO = modelMapper.map(user, AuthResponseDTO.class);
        return authResponseDTO;
    }

}
