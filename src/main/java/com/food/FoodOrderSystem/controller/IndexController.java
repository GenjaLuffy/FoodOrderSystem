package com.food.FoodOrderSystem.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.food.FoodOrderSystem.model.User;
import com.food.FoodOrderSystem.repository.UserRepository;
import com.food.FoodOrderSystem.service.UserService;

@Controller
public class IndexController {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private UserService userServie;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
//	@GetMapping("/")
//	public String getIndex() {
//		
//		return "index";
//	}
	
	@GetMapping("/about")
	public String getAbout() {
		
		return "about";
	}
	
	@GetMapping("/menu")
	public String getMenu() {
		
		return "Menu";
	}
	
	@GetMapping("/login")
	public String getLogin() {
		
		return "LoginForm";
	}
	
	@PostMapping("/login")
	public String postLogin(@ModelAttribute User u, Model model) {
		u.setPassword(passwordEncoder.encode(u.getPassword()));
		User usr = userServie.login(u.getUsername(), u.getPassword());
		
		if(usr != null) {
			return "redirect:setup";
		}
			model.addAttribute("error", "User Not Found!!!");
			return "LoginForm";
	}
	
	
	@GetMapping("/signup")
	public String getSignUp() {
		
		return "SignupForm";
	}
	
	@PostMapping("/signup")
	public String postSignUp(@ModelAttribute User user) {
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		userServie.signup(user);
		
		return "redirect:/login";
	}
	
	@GetMapping("/setup")
	public String setup(Principal p,Model model) {
		User u =userRepo.findByUsername(p.getName());
		model.addAttribute("fname",u.getFname());
		String role = u.getRole();
		if(role.equals("ADMIN"))
		return "redirect:admin/dashboard";
		else
			return "redirect:user/home";
	}
	
}
