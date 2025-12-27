package com.wtuananh.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wtuananh.exceptions.UserException;
import com.wtuananh.payload.dto.UserDto;
import com.wtuananh.payload.response.AuthResponse;
import com.wtuananh.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
	private final AuthService authService;
	
	@PostMapping("/signup")
	public ResponseEntity<AuthResponse> signupHandler(@RequestBody UserDto userDto) throws UserException{
		return ResponseEntity.ok(authService.signup(userDto));
	}
	
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> loginHandler(@RequestBody UserDto userDto) throws UserException{
		return ResponseEntity.ok(authService.login(userDto));
	}
}
