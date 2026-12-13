package com.MyBasket.E_commerce.Backend.MyBasket_App.dto;

import org.springframework.http.HttpStatus;

public record ErrorResponse(
        String message,
        HttpStatus status,
        int statusCode
) {
}
