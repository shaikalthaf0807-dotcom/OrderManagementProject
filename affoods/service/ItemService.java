package com.affoods.service;

import java.util.List;

import com.affoods.dto.AddItemRequestDTO;
import com.affoods.dto.ItemResponseDTO;
import com.affoods.dto.UpdateItemRequestDTO;
import com.affoods.dto.UpdateRatingDTO;

public interface ItemService {
	
	public ItemResponseDTO addItem(AddItemRequestDTO addItemRequestDTO);
	
	public List<ItemResponseDTO> getAllItems();
	
	public ItemResponseDTO getItemById(int id);
	
	public List<ItemResponseDTO> getByDiscountGreaterThan(Double discount);
	
	public String deleteByid(int id);
	
	public ItemResponseDTO updateitem(int id,UpdateItemRequestDTO dto);
	
	public ItemResponseDTO updateRatingOfItem(UpdateRatingDTO updateRatingDTO);
}
