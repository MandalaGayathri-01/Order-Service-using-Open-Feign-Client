package com.vcube.orderservice.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponse {

	Integer id;
	Restaurant Restaurant;
	FoodItems foodItems;
	
}
