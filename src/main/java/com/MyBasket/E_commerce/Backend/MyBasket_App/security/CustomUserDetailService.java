package com.MyBasket.E_commerce.Backend.MyBasket_App.security;

import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.User;
import com.MyBasket.E_commerce.Backend.MyBasket_App.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {


    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //fetch user from database:
        User user = userRepository.findByEmail(username).orElseThrow(() -> new BadCredentialsException("username or password invalid"));

        UserDetails userDetails = new CustomUserDetail(user);
        /*
            return type:


            data kis type ka hai:

         */
        return userDetails;
    }
}
