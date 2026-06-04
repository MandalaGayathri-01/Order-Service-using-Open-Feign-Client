package com.vcube.orderservice.response;

import lombok.Data;

@Data
public class FoodItems {

	private Integer id;
	private String name;
	private Double price;
	private Restaurant restaurant;
}
