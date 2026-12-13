package com.MyBasket.E_commerce.Backend.MyBasket_App.repository;


import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
