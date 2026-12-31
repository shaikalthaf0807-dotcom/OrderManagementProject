package com.affoods.model;

import org.hibernate.cache.spi.support.AbstractReadWriteAccess.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name="orderitem")
public class OrderItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int orderItemId;
	
	private int quantity;
	
	private double price;
	
	@ManyToOne
	@JoinColumn(name = "item_Id")
	private Items item;
	
	@ManyToOne
	@JoinColumn(name = "order_id")
	private Order order;

	public OrderItem(int quantity, double price, Items item) {
		super();
		this.quantity = quantity;
		this.price = price;
		this.item = item;
		
	}

	public OrderItem(int quantity, double price) {
		super();
		this.quantity = quantity;
		this.price = price;
		
	}
	
	

}
