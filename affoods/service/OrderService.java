package com.affoods.service;

import com.affoods.dto.OrderRequestDTO;
import com.affoods.dto.OrderResponseDTO;

public interface OrderService {
	
	public OrderResponseDTO placeOrders(OrderRequestDTO orderRequestDTO);

}
