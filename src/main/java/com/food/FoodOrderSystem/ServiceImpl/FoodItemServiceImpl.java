package com.food.FoodOrderSystem.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.FoodOrderSystem.model.FoodItems;
import com.food.FoodOrderSystem.repository.FoodRepository;
import com.food.FoodOrderSystem.service.FoodItemService;
@Service
public class FoodItemServiceImpl implements FoodItemService {
	
	@Autowired
	private FoodRepository foodRepo;

	@Override
	public void addFood(FoodItems foodItem) {
		foodRepo.save(foodItem);
		
	}

	@Override
	public void deleteFood(Long id) {
		foodRepo.deleteById(id);
		
	}

	@Override
	public void updateFood(FoodItems foodItem) {
		foodRepo.save(foodItem);
		
	}

	@Override
	public FoodItems getByFoodId(Long id) {
		
		return foodRepo.findById(id).get();
	}

	@Override
	public List<FoodItems> getAFoodItems() {
		
		return foodRepo.findAll();
	}

}
