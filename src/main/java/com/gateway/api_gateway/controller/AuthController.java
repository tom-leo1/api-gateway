package com.gateway.api_gateway.controller;

import com.gateway.api_gateway.model.User;
import com.gateway.api_gateway.repository.UserRepository;
import com.gateway.api_gateway.security.JwtUtility;

import com.gateway.api_gateway.utitlity.LoggerUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {


    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
    private final JwtUtility jwtUtility;

    public AuthController(UserRepository userRepository, JwtUtility jwtUtility) {
        this.userRepository = userRepository;
        this.jwtUtility = jwtUtility;
    }

    @PostMapping("/register")
    public User userRegistration(@RequestBody User user){
        String password = bCryptPasswordEncoder.encode(user.password());

        LoggerUtil.info("User Registration!!");

        return userRepository.save(new User(null, user.username(), password));
    }

    @PostMapping("/login")
    public String userLogin(@RequestBody User user){
        User userDetails = userRepository.findByUsername(user.username());
        if(bCryptPasswordEncoder.matches(user.password(), userDetails.password())){

            LoggerUtil.info("User login thilak application");
            return jwtUtility.generateToken(user.username());
        }else{
            return "Invalid Credentials";
        }
    }
}