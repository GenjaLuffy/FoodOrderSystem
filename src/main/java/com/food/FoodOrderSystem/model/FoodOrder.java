package com.food.FoodOrderSystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "order_tbl")
public class FoodOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double totalamount;
    private String status;

    @DateTimeFormat(iso = ISO.DATE)
    private LocalDate orderdate;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "order_foods",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "food_id")
    )
    private List<FoodItems> foods = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "userOrder_id")
    private User user;

    // Optional: method to calculate total amount dynamically
    public void calculateTotalAmount() {
        totalamount = foods.stream().mapToDouble(FoodItems::getPrice).sum();
    }
}