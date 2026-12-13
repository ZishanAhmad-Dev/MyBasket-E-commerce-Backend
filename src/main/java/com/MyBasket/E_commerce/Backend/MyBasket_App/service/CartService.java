package com.MyBasket.E_commerce.Backend.MyBasket_App.service;


import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.CartDto;

public interface CartService {
    CartDto getCart(Integer userId);
    CartDto addToCart(Integer userId, Long productId, int quantity);
}
