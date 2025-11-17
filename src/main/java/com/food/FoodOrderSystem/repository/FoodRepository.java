package com.food.FoodOrderSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.FoodOrderSystem.model.FoodItems;

public interface FoodRepository extends JpaRepository<FoodItems, Long> {

}
