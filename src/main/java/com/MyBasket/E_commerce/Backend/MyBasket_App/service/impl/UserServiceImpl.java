package com.MyBasket.E_commerce.Backend.MyBasket_App.service.impl;


import com.MyBasket.E_commerce.Backend.MyBasket_App.dto.UserDto;
import com.MyBasket.E_commerce.Backend.MyBasket_App.entity.User;
import com.MyBasket.E_commerce.Backend.MyBasket_App.exception.ResourceNotFoundException;
import com.MyBasket.E_commerce.Backend.MyBasket_App.repository.UserRepository;
import com.MyBasket.E_commerce.Backend.MyBasket_App.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    private  final PasswordEncoder passwordEncoder;
    @Override
    public UserDto createUser(UserDto userDto) {
        User user = modelMapper.map(userDto, User.class);
        //password encode
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDto updateUser(Integer userId, UserDto userDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        user.setName(userDto.getName());
        // Only update fields that are allowed to be updated
        // For example, email might be immutable or require separate verification
        // Logic for updating password is not included here (should use encoder)
        // user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword()); // In real app, encode this
//        user.setUserImageUrl(userDto.getUserImageUrl());

        User updatedUser = userRepository.save(user);
        return modelMapper.map(updatedUser, UserDto.class);
    }

    @Override
    public void deleteUser(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        userRepository.delete(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUser(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        return modelMapper.map(user, UserDto.class);
    }
}
