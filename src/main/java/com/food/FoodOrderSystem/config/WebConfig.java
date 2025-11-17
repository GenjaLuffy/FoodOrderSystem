package com.food.FoodOrderSystem.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/user/css/**")
                .addResourceLocations("classpath:/static/css/");
        registry.addResourceHandler("/user/js/**")
                .addResourceLocations("classpath:/static/js/");
        registry.addResourceHandler("/user/images/**")
                .addResourceLocations("classpath:/static/images/");
        registry.addResourceHandler("/user/fonts/**")
        .addResourceLocations("classpath:/static/fonts/");
    }
}
