package com.MyBasket.E_commerce.Backend.MyBasket_App.repository;


import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Integer>
{
        //username==email
        Optional<User> findByEmail(String username);
}
