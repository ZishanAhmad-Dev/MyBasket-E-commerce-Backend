package com.MyBasket.E_commerce.Backend.MyBasket_App.service;



import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(Integer userId);

    OrderDto getOrder(Long orderId);

    List<OrderDto> getUserOrders(Integer userId);
}
