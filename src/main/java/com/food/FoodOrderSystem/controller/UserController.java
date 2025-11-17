package com.food.FoodOrderSystem.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.food.FoodOrderSystem.model.Address;
import com.food.FoodOrderSystem.model.FoodItems;
import com.food.FoodOrderSystem.model.FoodOrder;
import com.food.FoodOrderSystem.model.User;
import com.food.FoodOrderSystem.repository.UserRepository;
import com.food.FoodOrderSystem.service.CustomUserDetailService;
import com.food.FoodOrderSystem.service.FoodItemService;
import com.food.FoodOrderSystem.service.FoodOrderService;
import com.food.FoodOrderSystem.service.UserService;

@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private FoodItemService foodService;
	
	@Autowired
	private FoodOrderService orderService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private UserRepository userRepo;
	
	@GetMapping("/home")
	public String getHome(Model model) {
		model.addAttribute("flist", foodService.getAFoodItems());
		return "index";
	}
	
	@GetMapping("/menu")
	public String getMenu(Model model) {
		model.addAttribute("flist", foodService.getAFoodItems());
		return "menu";
	}
	
	@GetMapping("/about")
	public String getAbout() {
		
		return "about";
	}
	
	@GetMapping("/book")
	public String getBook() {
		
		return "book";
	}
	
	@GetMapping("/profile")
    public String profile(Model model, Principal principal) {
        String username = principal.getName();
        User user = userRepo.findByUsername(username);

        if (user.getAddress() == null) {
            user.setAddress(new Address());
        }

        model.addAttribute("user", user);
        return "Profile";
    }

    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        User user = userRepo.findById(id).orElseThrow();
        if (user.getAddress() == null) {
            user.setAddress(new Address());
        }
        model.addAttribute("user", user);
        return "EditProfile";
    }

    @PostMapping("/update")
    public String updateUser(@ModelAttribute User user) {
        userRepo.save(user);
        return "redirect:/user/profile";
    }

	
	@GetMapping("/cart")
	public String getCart(Model model, Principal principal) {
	    String username = principal.getName();
	    User user = userService.findByUsername(username);

	    FoodOrder cart = orderService.getCartByUser(user);
	    model.addAttribute("cart", cart);
	    model.addAttribute("foods", cart.getFoods());
	    return "cart";
	}

	@PostMapping("/addOrder")
	public String addCart(@RequestParam Long foodId, Principal principal) {
	    String username = principal.getName();
	    User user = userService.findByUsername(username);

	    orderService.addFoodToCart(user, foodId);
	    return "redirect:/user/cart";
	}

	@PostMapping("/removeItem")
	public String removeItem(@RequestParam Long foodId, Principal principal) {
	    String username = principal.getName();
	    User user = userService.findByUsername(username);

	    orderService.removeFoodFromCart(user, foodId);
	    return "redirect:/user/cart";
	}

}
