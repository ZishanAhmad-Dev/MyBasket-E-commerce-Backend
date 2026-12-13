package com.MyBasket.E_commerce.Backend.MyBasket_App.dto;

import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemDto {
    private Long id;
    private Product product;
    private Integer quantity;
    // private Double totalPrice;
}
