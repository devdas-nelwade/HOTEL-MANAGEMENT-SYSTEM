package com.ey.Auth_service.service;


import com.ey.Auth_service.DTO.AuthRequestDTO;
import com.ey.Auth_service.DTO.LogInRequestDTO;
import com.ey.Auth_service.exception.InvalidCredentialsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthService {

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;

    private static final String USER_SERVICE_URL = "http://localhost:8081/api/getByName/";

    public String login(LogInRequestDTO logInRequestDTO) {

        String url = USER_SERVICE_URL + logInRequestDTO.getUserName();

        AuthRequestDTO requestDto = restTemplate.getForObject(url, AuthRequestDTO.class);

        if(requestDto == null || !bCryptPasswordEncoder.matches(logInRequestDTO.getPassword(),requestDto.getPassword())){
            throw new InvalidCredentialsException("Invalid username or password");
        }
        return "Login succesful";
    }
}
