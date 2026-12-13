package com.MyBasket.E_commerce.Backend.MyBasket_App.repository;


import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.Cart;
import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
