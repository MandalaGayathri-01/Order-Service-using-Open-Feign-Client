package com.vcube.orderservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.orderservice.response.FoodItems;
import com.vcube.orderservice.response.Restaurant;

@FeignClient(name="restaurantservice", url="http://localhost:8081/api/v1/restaurant")
public interface RestaurantClient {
	
	@GetMapping("/findRestaurant/{id}")
	Restaurant getRestaurant(@PathVariable ("id") Integer id);
	
	
	
	@GetMapping("/foodItemsList/{id}")
	List<FoodItems> getFoods(@PathVariable("id") Integer id);

}
