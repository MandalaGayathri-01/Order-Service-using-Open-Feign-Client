package com.vcube.orderservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="food_items")
@Data
public class FoodItems {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Integer id;
	
	String name;
	Double price;
	
	@ManyToOne
	@JoinColumn(name="restaurant_id", referencedColumnName="id")
	private Restaurant restaurant;
	
}
