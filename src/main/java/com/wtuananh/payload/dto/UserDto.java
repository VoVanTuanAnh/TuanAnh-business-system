package com.wtuananh.payload.dto;

import java.time.LocalDateTime;

import com.wtuananh.domain.UserRole;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class UserDto {
	
	private Long id;
	
	private String fullName;

	private String email;
	
	private String phone;
	
	private UserRole role;
	
	private String password;
	
	private LocalDateTime createAt;
	private LocalDateTime updateAt;
	private LocalDateTime lastLogin;
}
