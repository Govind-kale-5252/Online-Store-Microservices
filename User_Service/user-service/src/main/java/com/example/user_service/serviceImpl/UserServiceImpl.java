package com.example.user_service.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.user_service.dao.UserDao;
import com.example.user_service.dto.UserRequestDto;
import com.example.user_service.dto.UserResponseDto;
import com.example.user_service.dto.UserUpdateDto;
import com.example.user_service.entities.User;
import com.example.user_service.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserDao userDao;
    
    // Convert Entity to ResponseDTO
    private UserResponseDto convertToResponseDTO(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setAddress(user.getAddress());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
    
    // Convert RequestDTO to Entity
    private User convertToEntity(UserRequestDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword()); // In real app, encode this
        user.setPhone(dto.getPhone());
        user.setAddress(dto.getAddress());
        user.setCreatedAt(LocalDateTime.now());
        return user;
    }
    
    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDTO) {
        // Check if email already exists
        if (userDao.findByEmail(userRequestDTO.getEmail()) != null) {
            throw new RuntimeException("Email already exists!");
        }
        
        User user = convertToEntity(userRequestDTO);
        User savedUser = userDao.save(user);
        return convertToResponseDTO(savedUser);
    }
    
    @Override
    public List<UserResponseDto> getAllUsers() {
        List<User> users = userDao.findAll();
        return users.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userDao.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return convertToResponseDTO(user);
    }
    
    @Override
    public UserResponseDto updateUser(Long id, UserUpdateDto userUpdateDTO) {
        User existingUser = userDao.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        
        // Update only non-null fields
        if (userUpdateDTO.getName() != null) {
            existingUser.setName(userUpdateDTO.getName());
        }
        if (userUpdateDTO.getEmail() != null) {
            // Check if new email already exists (except current user)
            User userWithEmail = userDao.findByEmail(userUpdateDTO.getEmail());
            if (userWithEmail != null && !userWithEmail.getId().equals(id)) {
                throw new RuntimeException("Email already exists!");
            }
            existingUser.setEmail(userUpdateDTO.getEmail());
        }
        if (userUpdateDTO.getPhone() != null) {
            existingUser.setPhone(userUpdateDTO.getPhone());
        }
        if (userUpdateDTO.getAddress() != null) {
            existingUser.setAddress(userUpdateDTO.getAddress());
        }
        if (userUpdateDTO.getPassword() != null) {
            existingUser.setPassword(userUpdateDTO.getPassword()); // Encode in real app
        }
        
        User updatedUser = userDao.save(existingUser);
        return convertToResponseDTO(updatedUser);
    }
    
    @Override
    public void deleteUser(Long id) {
        if (!userDao.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userDao.deleteById(id);
    }
}
