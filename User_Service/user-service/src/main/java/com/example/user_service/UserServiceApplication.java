package com.example.user_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
		
		System.out.println("\n✅ USER SERVICE STARTED on port 8081");
		 System.out.println("🔗 Registered with Eureka: http://localhost:8761");
	}

}
