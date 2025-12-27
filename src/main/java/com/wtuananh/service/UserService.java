package com.wtuananh.service;

import java.util.List;

import com.wtuananh.exceptions.UserException;
import com.wtuananh.model.User;

public interface UserService {
	User getUserFromJwtToken(String token) throws UserException;
	User getCurrentUser() throws UserException;
	User getUserByEmail(String email) throws UserException;
	User getUserById(Long id) throws Exception;
	List<User> getAllUsers() throws UserException;
}
