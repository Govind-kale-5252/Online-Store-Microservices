package com.example.user_service.service;

import java.util.List;

import com.example.user_service.dto.UserRequestDto;
import com.example.user_service.dto.UserResponseDto;
import com.example.user_service.dto.UserUpdateDto;

public interface UserService {  
     
    UserResponseDto createUser(UserRequestDto userRequestDTO);
   
    List<UserResponseDto> getAllUsers();
  
    UserResponseDto getUserById(Long id);
   
    UserResponseDto updateUser(Long id, UserUpdateDto userUpdateDTO);
  
    void deleteUser(Long id);
}