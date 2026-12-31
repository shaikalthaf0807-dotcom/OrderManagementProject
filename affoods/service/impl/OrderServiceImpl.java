package com.affoods.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.affoods.dao.ItemRepository;
import com.affoods.dao.OrderRepository;
import com.affoods.dto.OrderItemRequestDTO;
import com.affoods.dto.OrderItemResponseDTO;
import com.affoods.dto.OrderRequestDTO;
import com.affoods.dto.OrderResponseDTO;
import com.affoods.exceptions.NoLimitedStockException;
import com.affoods.model.Items;
import com.affoods.model.Order;
import com.affoods.model.OrderItem;
import com.affoods.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
	
	@Autowired
	ItemRepository itemRepository;
	
	@Autowired
	OrderRepository orderRepository;
	
	@Override
	public OrderResponseDTO placeOrders(OrderRequestDTO orderRequestDTO) {
		
		Order order=new Order();
		 
		 
		 List<OrderItemRequestDTO> orderItemRequestDTO = orderRequestDTO.getOrderItemRequestDTO();
		 
		 List<OrderItem> orderItemsList=new ArrayList<OrderItem>();
		 
	//	 int currentQuantity=0;
		 
		 double finalOrderPrice=0;
		 
		
		 
		 for(OrderItemRequestDTO itemRequestDTO:orderItemRequestDTO) {
			 Items item = itemRepository.findById(itemRequestDTO.getItemId()).get();
			 
		//	 currentQuantity=item.getStockQuantity();
			 
			 OrderItem orderItem=new OrderItem();
			 
			 if(itemRequestDTO.getQuantity()>item.getStockQuantity()) {
				 throw new NoLimitedStockException("Quantity is :"+item.getStockQuantity()+ " less then ordered Quantity :" +itemRequestDTO.getQuantity());
			 }
			 
			 orderItem.setItem(item);
			 orderItem.setQuantity(orderItem.getQuantity());
			 double itemPrice=item.getPrice() * itemRequestDTO.getQuantity();
			 finalOrderPrice += itemPrice;
			 orderItem.setPrice(itemPrice);
			 orderItem.setOrder(order);
			 
			orderItemsList.add(orderItem);
			
		 }
		 
		 order.setOrderItem(orderItemsList);
		 order.setPrice(finalOrderPrice);
		 
		 Order savedOrder = orderRepository.save(order);
		 
		 OrderResponseDTO orderResponseDTO=new OrderResponseDTO();
		 
		 List<OrderItemResponseDTO> orderItemResponseDTOs=new ArrayList<OrderItemResponseDTO>();
		 List<OrderItem> orderItems = savedOrder.getOrderItem();
		 for(OrderItem orderItem:orderItems ) {
			 OrderItemResponseDTO orderItemResponseDTO=new OrderItemResponseDTO();
			 orderItemResponseDTO.setItemName(orderItem.getItem().getItemName());
			 orderItemResponseDTO.setQuantity(orderItem.getQuantity());
			 orderItemResponseDTO.setPrice(orderItem.getItem().getPrice());
			 orderItemResponseDTO.setSubtotal(orderItem.getPrice());
			 
			 orderItemResponseDTOs.add(orderItemResponseDTO);
		 }
		 
		 orderResponseDTO.setOrderId(order.getOrderId());
		 orderResponseDTO.setOrderItemResponseDTO(orderItemResponseDTOs);
		 orderResponseDTO.setTotalprice(order.getPrice());
		 
		 
		return orderResponseDTO;
	}
	
}
