package com.wtuananh.service.impl;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.wtuananh.configuration.JwtProvider;
import com.wtuananh.exceptions.UserException;
import com.wtuananh.model.User;
import com.wtuananh.repository.UserRepository;
import com.wtuananh.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

	private final UserRepository userRepository;
	private final JwtProvider jwtProvider;
	
	@Override
	public User getUserFromJwtToken(String token) throws UserException {
		String email = jwtProvider.getEmailFromToken(token);
		User user = userRepository.findByEmail(email);
		
		if(user == null) {
			throw new UserException("Invalid Token");
		}
		
		return user;
	}

	@Override
	public User getCurrentUser() throws UserException {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.findByEmail(email);
		
		if(user == null) {
			throw new UserException("User not found !");
		}
		
		return null;
	}

	@Override
	public User getUserByEmail(String email) throws UserException {
		User user = userRepository.findByEmail(email);
				
				if(user == null) {
					throw new UserException("User not found !");
				}
		return null;
	}

	@Override
	public User getUserById(Long id) throws Exception {
		return userRepository.findById(id).orElseThrow(
				() -> new Exception("User not found !")
				);
	}

	@Override
	public List<User> getAllUsers() {
		
		return userRepository.findAll();
	}

}
