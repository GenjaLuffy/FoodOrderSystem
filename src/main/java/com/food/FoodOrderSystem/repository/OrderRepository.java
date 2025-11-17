package com.food.FoodOrderSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.FoodOrderSystem.model.FoodOrder;
import com.food.FoodOrderSystem.model.User;

public interface OrderRepository extends JpaRepository<FoodOrder, Long> {

	Optional<FoodOrder> findByUserAndStatus(User user, String string);

}
