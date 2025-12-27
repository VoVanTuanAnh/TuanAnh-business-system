package com.wtuananh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wtuananh.model.User;

public interface UserRepository extends JpaRepository<User, Long>{
	User findByEmail(String email);
}
