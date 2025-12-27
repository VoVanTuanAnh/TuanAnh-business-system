package com.wtuananh.service;

import com.wtuananh.exceptions.UserException;
import com.wtuananh.payload.dto.UserDto;
import com.wtuananh.payload.response.AuthResponse;

public interface AuthService {
	
	AuthResponse signup(UserDto userDto) throws UserException;
	AuthResponse login(UserDto userDto) throws UserException;
}
