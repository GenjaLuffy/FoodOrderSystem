package com.food.FoodOrderSystem.service;

import java.util.List;

import com.food.FoodOrderSystem.model.FoodOrder;
import com.food.FoodOrderSystem.model.User;

public interface FoodOrderService {
	void saveOrder(FoodOrder foodOrder);
	void deleteOrder(Long id);
	FoodOrder getById(Long id);
	FoodOrder getCartByUser(User user);
	void addFoodToCart(User user, Long foodId);
	void removeFoodFromCart(User user, Long foodId);
	List<FoodOrder> getAllOrder();
}
