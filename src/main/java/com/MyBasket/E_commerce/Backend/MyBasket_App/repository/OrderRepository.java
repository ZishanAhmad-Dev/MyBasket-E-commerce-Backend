package com.MyBasket.E_commerce.Backend.MyBasket_App.repository;

import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.Order;
import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
