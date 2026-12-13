package com.MyBasket.E_commerce.Backend.MyBasket_App.dto;

public record ValidationErrorResponse(
        String field,
        String message
) {
}
