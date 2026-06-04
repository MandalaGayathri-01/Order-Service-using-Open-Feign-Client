package com.vcube.orderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.orderservice.model.Order;
import com.vcube.orderservice.response.OrderResponse;
import com.vcube.orderservice.service.OrderService;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

	@Autowired
	OrderService orderService;
	
	@PostMapping("/placeOrder")
	Order placeOrder(@RequestBody Order order) {
		return orderService.placeOrder(order);
	}
	
	@GetMapping("/getOrder/{id}")
	ResponseEntity<OrderResponse> getOrderdetails(@PathVariable Integer id){
		return orderService.getOrderDetails(id);
	}
}
