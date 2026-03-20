package com.example.user_service.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.user_service.entities.User;

@Repository
public interface UserDao extends JpaRepository<User, Long>{
	

	User findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    boolean existsByPhone(String phone);

}
