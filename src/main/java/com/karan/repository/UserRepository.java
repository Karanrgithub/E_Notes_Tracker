package com.karan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.karan.entity.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Integer>{

	public boolean existsByEmail(String email);
	
	public User findByEmail(String email);
}
