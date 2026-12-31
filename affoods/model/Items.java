package com.affoods.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name="items")
public class Items {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int itemId;
	
	private String itemName;
	
	private double price;
	
	private int stockQuantity;
	
	private double rating;
	
	private double discount;

	public Items(String itemName, double price, int stockQuantity, double rating, double discount) {
		super();
		this.itemName = itemName;
		this.price = price;
		this.stockQuantity = stockQuantity;
		this.rating = rating;
		this.discount = discount;
	}
	
	

}
