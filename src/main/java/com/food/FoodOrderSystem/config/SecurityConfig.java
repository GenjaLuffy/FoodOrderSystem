package com.food.FoodOrderSystem.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.food.FoodOrderSystem.controller.AdminController;
import com.food.FoodOrderSystem.service.CustomUserDetailService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private CustomUserDetailService customUserService;

   
	// User Configuration for Authentication
	@Bean
	public DaoAuthenticationProvider userConfigWithDB() {
		DaoAuthenticationProvider user = new DaoAuthenticationProvider();
		user.setUserDetailsService(customUserService);
		user.setPasswordEncoder(passwordEncoder());
		
		return user;
	}
	
	
	// User Configuration for Authorization
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpRequest) throws Exception{
        httpRequest.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(req -> req
                		 		.requestMatchers("/css/**", "/js/**", "/images/**", "/fonts/**").permitAll()
                                .requestMatchers("/login", "/signup", "/about", "/menu", "/").permitAll()
                                .requestMatchers("/user/**").hasRole("USER")
                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                .anyRequest().authenticated()
                )
                .formLogin(loginForm -> loginForm
                			.loginPage("/login")
                			.loginProcessingUrl("/login")
                			.defaultSuccessUrl("/setup",true)
                			.permitAll()
                		)
        
        		.logout(lg -> lg
        					.logoutSuccessUrl("/index")
        					.permitAll()
        				);

		 return httpRequest.build();
	}
	
	
	
	// Password Encoder
	@Bean
	public PasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
	}
}
