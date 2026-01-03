package com.market.market.Dto;


public record LoginRequest(
    String email,
    String password
) {
}