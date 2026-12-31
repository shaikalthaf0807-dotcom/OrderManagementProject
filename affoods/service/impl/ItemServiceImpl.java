package com.affoods.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.affoods.dao.ItemRepository;
import com.affoods.dto.AddItemRequestDTO;
import com.affoods.dto.ItemResponseDTO;
import com.affoods.dto.UpdateItemRequestDTO;
import com.affoods.dto.UpdateRatingDTO;
import com.affoods.exceptions.GreaterRatingException;
import com.affoods.exceptions.ItemNotFoundException;
import com.affoods.model.Items;
import com.affoods.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService{
	
	@Autowired
	ItemRepository itemRepository;
	@Override
	public ItemResponseDTO addItem(AddItemRequestDTO addItemRequestDTO) {
		Items item=new Items();
		item.setItemName(addItemRequestDTO.getItemName());
		item.setPrice(addItemRequestDTO.getPrice());
		item.setStockQuantity(addItemRequestDTO.getStockQuantity());
		item.setDiscount(addItemRequestDTO.getDiscount());
		item.setRating(0);
		
		Items savedItem = itemRepository.save(item);
		
		ItemResponseDTO responseDTO=new ItemResponseDTO();
		BeanUtils.copyProperties(savedItem, responseDTO);
		return responseDTO;
				
		
	}
	@Override
	public List<ItemResponseDTO> getAllItems() {
		List<Items> allitems = itemRepository.findAll();
				List<ItemResponseDTO> list2 = allitems
				.stream()
				.map(items -> {
					ItemResponseDTO list=new ItemResponseDTO();
					BeanUtils.copyProperties(items, list);
					return list;
				})
				.toList();
		return list2;
	}
	@Override
	public ItemResponseDTO getItemById(int id) {
		 Items items = itemRepository.findById(id).orElseThrow(() -> new ItemNotFoundException("Item not Found with  "+ id));
		ItemResponseDTO dto=new ItemResponseDTO();
		BeanUtils.copyProperties(items, dto);
		return dto;
	}
	@Override
	public List<ItemResponseDTO> getByDiscountGreaterThan(Double discount) {
		List<Items> itemsList = itemRepository.findAll();
		if(discount==null) {
			return itemsList.stream()
			.map(list->{
				ItemResponseDTO dto=new ItemResponseDTO();
				BeanUtils.copyProperties(list, dto);
				return dto;
			})
			.toList();
		}
   List<ItemResponseDTO> list2 = itemsList
								.stream()
								.filter(list->list.getDiscount()>discount)
								.map(itemList->{
									ItemResponseDTO dto=new ItemResponseDTO();
									BeanUtils.copyProperties(itemList, dto);
									return dto;
								})
								.toList();
					return list2;
	}
	@Override
	public String deleteByid(int id) {
		itemRepository.deleteById(id);
		return "Deleted item ID: "+id;
	}
	@Override
	public ItemResponseDTO updateitem(int id, UpdateItemRequestDTO dto) {
		Items items = itemRepository.findById(id).get();
		BeanUtils.copyProperties(dto, items);
		Items saveditem = itemRepository.save(items);
		ItemResponseDTO responseDTO=new ItemResponseDTO();
		BeanUtils.copyProperties(saveditem, responseDTO);
		return responseDTO;
	}
	
	@Override
	public ItemResponseDTO updateRatingOfItem(UpdateRatingDTO updateRatingDTO) {
		if(updateRatingDTO.getRating() < 1.0 || updateRatingDTO.getRating() > 5.0) {
			throw new GreaterRatingException("Rating should be between 1.0 to 5.0");
		}
		int updateRating = itemRepository.updateRating(updateRatingDTO.getItemId(),updateRatingDTO.getRating());
		System.out.println(updateRatingDTO.getItemId()+" "+updateRatingDTO.getRating());
		Items items = itemRepository.findById(updateRating).get();
		ItemResponseDTO dto=new ItemResponseDTO();
		BeanUtils.copyProperties(items, dto);
		return dto;
	
	}
	
	
	
}
