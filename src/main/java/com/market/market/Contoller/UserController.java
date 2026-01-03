package com.market.market.Contoller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.market.market.Dto.RegisterRequest;
import com.market.market.Dto.UserResponse;
import com.market.market.Entity.User;
import com.market.market.Mapper.UseMappeer;
import com.market.market.Service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private UseMappeer  useMappeer;
    @GetMapping("/")
        public String home(){
            return "Welcome to the Market Application!";
        }
        
    @GetMapping("/users")
    public List<UserResponse> getUsers(){
        return userService.getAll().stream().map(useMappeer::toUserResponseDto).collect(Collectors.toList());
    }
    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request){ {
        User user = useMappeer.toUser(request);
        userService.registerUser(user);
        return "User registered successfully";
    }


   
    
    
    
    }
    
}