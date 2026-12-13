package com.MyBasket.E_commerce.Backend.MyBasket_App.controller;



import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.LoginRequest;
import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.TokenResponse;
import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.UserDto;
import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.User;
import com.MyBasket.E_commerce.Backend.MyBasket_App.exception.ResourceNotFoundException;
import com.MyBasket.E_commerce.Backend.MyBasket_App.repository.UserRepository;
import com.MyBasket.E_commerce.Backend.MyBasket_App.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
//@CrossOrigin(origins = {"http://localhost:3000","https://frontend.com"})

public class AuthController {

    //api for generating token: login

    private final AuthenticationManager authenticationManager;

    private final UserRepository userRepository;

    private  final ModelMapper modelMapper;

    private  final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> generateToken(@RequestBody LoginRequest loginRequest) {

        //email id and password
        try {

            //created the obeject of auhtentication[username, password]
            var authentication = new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword());
            Authentication authenticatedObject = authenticationManager.authenticate(authentication);
            //we can fetch user from database
            User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(() -> new ResourceNotFoundException("user not found"));
            if (!user.isEnable()) {
                throw new DisabledException("User is disabled. Contact to admin");
            }

            //authentication, user, user disable bhi hai

            // access token generate karo
            String accessToken=jwtService.generateAccessToken(user);
            String refreshToken= jwtService.generateRefreshToken(user);
            var tokenResponse= new TokenResponse();

            tokenResponse.setUser(modelMapper.map(user, UserDto.class));
            tokenResponse.setAccessToken(accessToken);
            tokenResponse.setRefreshToken(refreshToken);
            return new ResponseEntity<>(tokenResponse, HttpStatus.OK);



        } catch (AuthenticationException e) {
            e.printStackTrace();
            throw new BadCredentialsException("Invalid email or password");
        }


    }

}
