package com.affoods.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.affoods.dto.AddItemRequestDTO;
import com.affoods.dto.ItemResponseDTO;
import com.affoods.dto.UpdateItemRequestDTO;
import com.affoods.dto.UpdateRatingDTO;
import com.affoods.service.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController {
	
	@Autowired
	ItemService itemService;
	
	
	@PostMapping("/add")
	public ResponseEntity<ItemResponseDTO> addItem(@RequestBody AddItemRequestDTO addItemRequestDTO) {
		ItemResponseDTO itemResponseDTO = itemService.addItem(addItemRequestDTO);
		return new ResponseEntity<>(itemResponseDTO,HttpStatus.CREATED);
	}
	
	@GetMapping
	public List<ItemResponseDTO> getAllItems(){
		return itemService.getAllItems();
	}
	
	@GetMapping("/{id}")
	public ItemResponseDTO getItemById(@PathVariable int id) {
		return itemService.getItemById(id);
	}
	
	@GetMapping("/byDiscount")
	public List<ItemResponseDTO> getItemByDiscountGreaterThan(@RequestParam(required = false) Double discount){
		return itemService.getByDiscountGreaterThan(discount);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteitem(@PathVariable int id) {
		return itemService.deleteByid(id);
	}
	
	@PutMapping("/update/{id}")
	public ItemResponseDTO update(@PathVariable int id, @RequestBody  UpdateItemRequestDTO updateItemRequestDTO) {
		return itemService.updateitem(id, updateItemRequestDTO);
	}
	
	@PutMapping("/rating")
	public ItemResponseDTO updateItemRating(@RequestBody UpdateRatingDTO updateRatingDTO) {
		return itemService.updateRatingOfItem(updateRatingDTO);
	}

}
