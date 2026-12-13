package com.MyBasket.E_commerce.Backend.MyBasket_App.entity;

import jakarta.persistence.*;

@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private  String street;
    private  String city;
    private  String state;
    private  String pincode;

    //responsible for foreign key
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

}
