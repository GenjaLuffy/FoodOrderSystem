package com.food.FoodOrderSystem.ServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.FoodOrderSystem.model.FoodItems;
import com.food.FoodOrderSystem.model.FoodOrder;
import com.food.FoodOrderSystem.model.User;
import com.food.FoodOrderSystem.repository.FoodRepository;
import com.food.FoodOrderSystem.repository.OrderRepository;
import com.food.FoodOrderSystem.service.FoodOrderService;
@Service
public class FoodOrderServiceImpl implements FoodOrderService {

	@Autowired
	private OrderRepository orderRepo;
	
	@Autowired
	private FoodRepository foodRepo;

	@Override
	public void saveOrder(FoodOrder foodOrder) {
		orderRepo.save(foodOrder);
		
	}

	@Override
	public void deleteOrder(Long id) {
		orderRepo.deleteById(id);
	}


	@Override
	public FoodOrder getById(Long id) {
		
		return orderRepo.findById(id).get();
	}

	@Override
	public FoodOrder getCartByUser(User user) {
		return orderRepo.findByUserAndStatus(user, "CART").orElseGet(() -> {
            FoodOrder newCart = new FoodOrder();
            newCart.setUser(user);
            newCart.setStatus("CART");
            newCart.setOrderdate(LocalDate.now());
            newCart.setFoods(new ArrayList<>());
            return orderRepo.save(newCart);
        });
	}

	@Override
	public void addFoodToCart(User user, Long foodId) {
		FoodOrder cart = getCartByUser(user);
		FoodItems food = foodRepo.findById(foodId).orElseThrow(() -> new RuntimeException("Food not found"));
		cart.getFoods().add(food);
		double total = cart.getFoods().stream().mapToDouble(FoodItems::getPrice).sum();
		cart.setTotalamount(total);
		orderRepo.save(cart);
	}

	@Override
	public void removeFoodFromCart(User user, Long foodId) {
		FoodOrder cart = getCartByUser(user);
        cart.getFoods().removeIf(f -> f.getId().equals(foodId));

        // Recalculate total
        double total = cart.getFoods().stream().mapToDouble(FoodItems::getPrice).sum();
        cart.setTotalamount(total);

        orderRepo.save(cart);
    }

	@Override
	public List<FoodOrder> getAllOrder() {
		return orderRepo.findAll();
	}
}
