package com.food.FoodOrderSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.FoodOrderSystem.model.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Long> {
	
	User findByUsername(String username);
	User findByUsernameAndPassword(String username, String password);
	
}
