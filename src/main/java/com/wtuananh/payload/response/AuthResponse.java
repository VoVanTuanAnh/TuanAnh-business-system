package com.wtuananh.payload.response;

import com.wtuananh.payload.dto.UserDto;

import lombok.Data;

@Data
public class AuthResponse {

	private String jwt;
	private String messange;
	private UserDto user;
}
