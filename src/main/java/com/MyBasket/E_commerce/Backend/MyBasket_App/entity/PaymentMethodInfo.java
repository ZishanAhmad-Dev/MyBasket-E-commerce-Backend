package com.MyBasket.E_commerce.Backend.MyBasket_App.entity;

import jakarta.persistence.*;

@Entity
public class PaymentMethodInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private  User user;

    @OneToOne
    private  Payment payment;

    @Embedded
    private UPI upi;

//    private Card card;

//    private NetBanking netBanking;

    @Embedded
    private Cod cod;

}
