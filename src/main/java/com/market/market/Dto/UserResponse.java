package com.market.market.Dto;

public record UserResponse(
    Integer id,
    String fullname,
    String email,
    String phone_number
   
) {
}
