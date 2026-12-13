package com.MyBasket.E_commerce.Backend.MyBasket_App.entity;

import jakarta.persistence.*;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @OneToOne
    @JoinColumn(name = "order_id")
    private  Order order;


    @Enumerated(EnumType.STRING)
    private  PaymentStatus status=PaymentStatus.PENDING;

    @Enumerated
    private  PaymentMethod method=PaymentMethod.COD;


    @OneToOne(mappedBy = "payment")
    private  PaymentMethodInfo paymentMethodInfo;




}
