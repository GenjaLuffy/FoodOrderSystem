package com.food.FoodOrderSystem.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.food.FoodOrderSystem.model.FoodItems;
import com.food.FoodOrderSystem.service.FoodItemService;
import com.food.FoodOrderSystem.service.FoodOrderService;
import com.food.FoodOrderSystem.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminController {
	@Autowired
    private final SecurityFilterChain filterChain;
	
	@Autowired
	private FoodItemService foodService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private FoodOrderService orderService;

    AdminController(SecurityFilterChain filterChain) {
        this.filterChain = filterChain;
    }
	
	@GetMapping("/dashboard")
	public String getAdmin(Model model) {
		int totalUser = userService.getAllUser().size();
		int totalOrder= orderService.getAllOrder().size();
		model.addAttribute("order",orderService.getAllOrder());
		model.addAttribute("user", totalUser);
		model.addAttribute("totalOrder", totalOrder);
		return "admin/AdminDashBoard";
	}
	
	@GetMapping("/menu")
	public String getMenu(Model model) {
		model.addAttribute("fList",foodService.getAFoodItems());
		return "admin/Menu";
	}
	
	@GetMapping("/order")
	public String getOrder(Model model) {
		model.addAttribute("order",orderService.getAllOrder());
		return "admin/Order";
	}
	
	@GetMapping("/orderdelete/{id}")
	public String deleteOrder(@PathVariable("id") Long orderId, RedirectAttributes redirectAttributes) {
	    try {
	        orderService.deleteOrder(orderId); // Delete the order
	        redirectAttributes.addFlashAttribute("success", "Order deleted successfully!");
	    } catch (Exception e) {
	        redirectAttributes.addFlashAttribute("error", "Failed to delete order: " + e.getMessage());
	    }
	    return "redirect:/admin/order"; // <-- corrected path
	}

	
	@GetMapping("/customer")
	public String getCustomer(Model model) {
		model.addAttribute("customer",userService.getAllUser());
		return "admin/Customer";
	}
	
	@GetMapping("/inventory")
	public String getInventory() {
		
		return "admin/Inventory";
	}
	
	@GetMapping("/additem")
	public String getAddItem() {
		
		return "admin/AddItems";
	}
	
	@PostMapping("/additem")
	public String postAddItem(@ModelAttribute FoodItems foodItem, @RequestParam("image") MultipartFile image,Model model) {
		if(!image.isEmpty()) {
			try {
				Files.copy(image.getInputStream(),Path.of("src/main/resources/static/images/"+image.getOriginalFilename()),StandardCopyOption.REPLACE_EXISTING);
				foodItem.setImg(image.getOriginalFilename());
				foodService.addFood(foodItem);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return "redirect:/admin/menu";
	}
	
	
	@GetMapping("/delete")
	public String delete(@RequestParam("id") Long id) {
		foodService.deleteFood(id);
		return "redirect:menu";
	}
	
	@GetMapping("/edit")
	public String edit(@RequestParam("id") Long id, Model model) {
		model.addAttribute("fModel",foodService.getByFoodId(id));
		return "admin/FoodEdit";
	}
	
	@PostMapping("/update")
	public String updateFoodItem(@ModelAttribute FoodItems fItem,
	                             @RequestParam("image") MultipartFile image,
	                             Model model) {
	    try {
	        // Check if a new image is uploaded
	        if (!image.isEmpty()) {
	            String fileName = image.getOriginalFilename();
	            // Save new image in static/images folder (same as add)
	            Path path = Paths.get("src/main/resources/static/images/" + fileName);
	            Files.copy(image.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

	            // Update DB with new image filename
	            fItem.setImg(fileName);
	        } else {
	            // Keep old image if no new image is selected
	            FoodItems existingItem = foodService.getByFoodId(fItem.getId());
	            fItem.setImg(existingItem.getImg());
	        }

	        // Update food item in DB
	        foodService.updateFood(fItem);

	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    return "redirect:/admin/menu";
	}

}
