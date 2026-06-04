package com.vcube.orderservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.vcube.orderservice.client.RestaurantClient;
import com.vcube.orderservice.model.Order;
import com.vcube.orderservice.repository.OrderRepo;
import com.vcube.orderservice.response.FoodItems;
import com.vcube.orderservice.response.OrderResponse;
import com.vcube.orderservice.response.Restaurant;

@Service
public class OrderService {

	@Autowired
	OrderRepo orderRepo;

	@Autowired
	RestaurantClient restaurantClient;
	
	public Order placeOrder(Order order){
		return orderRepo.save(order);
	}

	public ResponseEntity<OrderResponse> getOrderDetails(Integer id) {

		Order order = orderRepo.findById(id).orElseThrow();
		Integer restaurant_id = order.getFoodItemId();

		Restaurant restaurant = restaurantClient.getRestaurant(restaurant_id);
		List<FoodItems> foodItemsList = restaurantClient.getFoods(restaurant_id);

		FoodItems selected = foodItemsList.stream()
				.filter(f -> f.getId().equals(order.getFoodItemId())).findFirst()
				.orElseThrow();

		return ResponseEntity.ok(new OrderResponse(order.getId(),restaurant,selected));
	}
}
