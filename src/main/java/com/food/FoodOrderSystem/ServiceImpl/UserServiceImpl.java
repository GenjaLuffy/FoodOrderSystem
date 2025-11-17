package com.food.FoodOrderSystem.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.FoodOrderSystem.model.User;
import com.food.FoodOrderSystem.repository.UserRepository;
import com.food.FoodOrderSystem.service.UserService;
@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepo;
	
	@Override
	public void signup(User user) {
		userRepo.save(user);
		
	}

	@Override
	public User login(String un, String psw) {
		
		return userRepo.findByUsernameAndPassword(un,psw);
	}

	@Override
	public User findByUsername(String username) {
		return userRepo.findByUsername(username);
	}

	@Override
	public List<User> getAllUser() {
		
		return userRepo.findAll();
	}
	
}
