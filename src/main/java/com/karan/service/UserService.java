package com.karan.service;

import com.karan.entity.User;

public interface UserService {

	public User saveUser(User user);
	
	public boolean existByEmail(String email);
}
