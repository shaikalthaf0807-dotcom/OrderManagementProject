package com.affoods.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.affoods.dto.OrderRequestDTO;
import com.affoods.dto.OrderResponseDTO;
import com.affoods.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {
	
	@Autowired
	OrderService orderService;
	
	@PostMapping
	public OrderResponseDTO placeOrder(@RequestBody OrderRequestDTO orderRequestDTO) {
		return orderService.placeOrders(orderRequestDTO);
	}
	
}
