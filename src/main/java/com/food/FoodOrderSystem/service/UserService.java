package com.food.FoodOrderSystem.service;

import java.util.List;

import com.food.FoodOrderSystem.model.User;

public interface UserService {
	 
	void signup(User user);
	User login(String un ,String psw);
	User findByUsername(String username);
	List<User> getAllUser();
}
