package com.affoods.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ItemNotFoundException.class)
	public ResponseEntity<String> handleItemNotFoundException(ItemNotFoundException itemNotFoundException) {
		return new ResponseEntity<>(itemNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(GreaterRatingException.class)
	public ResponseEntity<String> handleGreaterRatingException(GreaterRatingException greaterRatingException){
		return new ResponseEntity<String>(greaterRatingException.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(NoLimitedStockException.class)
	public ResponseEntity<String> handleNoLimitedStockException(NoLimitedStockException limitedStockException){
		return new ResponseEntity<String>(limitedStockException.getMessage(), HttpStatus.NOT_ACCEPTABLE);
	}
}
