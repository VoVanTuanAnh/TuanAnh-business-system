package com.wtuananh.service.impl;

import java.time.LocalDateTime;
import java.util.Collection;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wtuananh.configuration.JwtProvider;
import com.wtuananh.domain.UserRole;
import com.wtuananh.exceptions.UserException;
import com.wtuananh.mapper.UserMapper;
import com.wtuananh.model.User;
import com.wtuananh.payload.dto.UserDto;
import com.wtuananh.payload.response.AuthResponse;
import com.wtuananh.repository.UserRepository;
import com.wtuananh.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

	private final JwtProvider jwtProvider;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final CustomUserImplementation customUserImplementation;
	
	@Override
	public AuthResponse signup(UserDto userDto) throws UserException {
		User user = userRepository.findByEmail(userDto.getEmail());
		if (user != null) {
			throw new UserException("Email id already registered");
		}
		if(userDto.getRole().equals(UserRole.ROLE_ADMIN)) {
			throw new UserException("Role admin is not allow !");
		}
		
		User newUser = new User();
		newUser.setEmail(userDto.getEmail());
		newUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
		newUser.setRole(userDto.getRole());
		newUser.setFullName(userDto.getFullName());
		newUser.setPhone(userDto.getPhone());
		newUser.setLastLogin(LocalDateTime.now());
		newUser.setCreateAt(LocalDateTime.now());
		newUser.setUpdateAt(LocalDateTime.now());
		User savedUser = userRepository.save(newUser);
		Authentication authentication = new UsernamePasswordAuthenticationToken(userDto.getEmail(),userDto.getPassword());
		
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		String jwt = jwtProvider.generateToken(authentication);
		
		AuthResponse authResponse = new AuthResponse();
		authResponse.setJwt(jwt);
		authResponse.setMessange("Registered Successfully");
		authResponse.setUser(UserMapper.toDTO(savedUser));
		
		
		return authResponse;
	}

	@Override
	public AuthResponse login(UserDto userDto) throws UserException {
		String email = userDto.getEmail();
		String password = userDto.getPassword();
		Authentication authentication = authenticate(email, password);
		
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
		
		String role = authorities.iterator().next().getAuthority();
		
		String jwt = jwtProvider.generateToken(authentication);
		
		User user = userRepository.findByEmail(email);
		
		user.setLastLogin(LocalDateTime.now());
		userRepository.save(user);
		
		AuthResponse authResponse = new AuthResponse();
		authResponse.setJwt(jwt);
		authResponse.setMessange("Login Successfully");
		authResponse.setUser(UserMapper.toDTO(user));
		
		
		return authResponse;
	}

	private Authentication authenticate(String email, String password) throws UserException {
		UserDetails userDetails = customUserImplementation.loadUserByUsername(email);
		
		if( userDetails == null ) {
			throw new UserException("Email id doesn't exist" + email);
		}
		if(!passwordEncoder.matches(password, userDetails.getPassword())) {
			throw new UserException("Password doesn't match !");
		}
		
		
		return new UsernamePasswordAuthenticationToken(userDetails,null, userDetails.getAuthorities());
	}

	

}
