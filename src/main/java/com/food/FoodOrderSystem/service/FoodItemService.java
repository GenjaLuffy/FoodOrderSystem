package com.food.FoodOrderSystem.service;

import java.util.List;
import com.food.FoodOrderSystem.model.FoodItems;

public interface FoodItemService {
	
	void addFood(FoodItems foodItem);
	void deleteFood(Long id);
	void updateFood(FoodItems foodItem);
	FoodItems getByFoodId(Long id);
	
	List<FoodItems>	 getAFoodItems();
}
