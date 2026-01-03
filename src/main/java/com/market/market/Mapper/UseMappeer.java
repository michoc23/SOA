package com.market.market.Mapper;

import org.springframework.stereotype.Component;

import com.market.market.Dto.RegisterRequest;
import com.market.market.Dto.UserResponse;
import com.market.market.Entity.User;

@Component
public class UseMappeer {


    public UserResponse toUserResponseDto(User user){
         return new UserResponse(
            user.getId(),user.getFullname(),
            user.getEmail(),user.getPhone_number()
        );
    }

    public User toUser(RegisterRequest registerRequest) {
        return new User(registerRequest.email(),registerRequest.fullname(),
                        registerRequest.phone_number(),registerRequest.password()
                        
    );
    }



}
