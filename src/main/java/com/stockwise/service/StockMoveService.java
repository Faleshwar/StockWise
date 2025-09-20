package com.stockwise.service;

import java.util.List;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.stockwise.constant.MovementType;
import com.stockwise.dto.StockMoveDto;
import com.stockwise.exception.ProductException;

public interface StockMoveService {

	
	StockMoveDto addInStock(StockMoveDto stockMoveDto, long productId) throws ProductException, UsernameNotFoundException;
	StockMoveDto addOutStock(StockMoveDto stockMoveDto, long productId) throws ProductException, UsernameNotFoundException;
	
	List<StockMoveDto> getAllStockMove();
	
	List<StockMoveDto> findStockByProduct(String productName);
	
	List<StockMoveDto> findStockMoveByMovementType(MovementType movementType);
	
	List<StockMoveDto> findByDateBetween(String startDate, String endDate);
	
}
