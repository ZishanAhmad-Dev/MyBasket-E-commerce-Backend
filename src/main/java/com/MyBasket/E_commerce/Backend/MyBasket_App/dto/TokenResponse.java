package com.MyBasket.E_commerce.Backend.MyBasket_App.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenResponse {

    private  String accessToken;
    private  String refreshToken;
    private  UserDto user;

}
