package com.stockwise.dto;

import java.time.LocalDateTime;

import com.stockwise.constant.MovementType;
import com.stockwise.constant.StockInReason;
import com.stockwise.constant.StockOutReason;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;


public class StockMoveDto {

	private long id;

	private MovementType type;

	@NotNull(message = "Quantity is required")
	@Min(value = 1, message = "Quantity must be at least 1")
	private Integer quantity;

	@NotNull(message = "Stock in reason is required")
	private StockInReason stockInReason;

	@NotNull(message = "Stock out reason is required")
	private StockOutReason stockOutReason;

	private LocalDateTime dateTime;
	
	private UserDto user;
	
	private ProductDto product;
	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public MovementType getType() {
		return type;
	}

	public void setType(MovementType type) {
		this.type = type;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public StockInReason getStockInReason() {
		return stockInReason;
	}

	public void setStockInReason(StockInReason stockInReason) {
		this.stockInReason = stockInReason;
	}

	public StockOutReason getStockOutReason() {
		return stockOutReason;
	}

	public void setStockOutReason(StockOutReason stockOutReason) {
		this.stockOutReason = stockOutReason;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

	
	public StockMoveDto() {
		
	}

	public UserDto getUser() {
		return user;
	}

	public void setUser(UserDto user) {
		this.user = user;
	}

	public ProductDto getProduct() {
		return product;
	}

	public void setProduct(ProductDto product) {
		this.product = product;
	}

	public StockMoveDto(long id, MovementType type, Integer quantity, StockInReason stockInReason,
			StockOutReason stockOutReason, LocalDateTime dateTime, UserDto user, ProductDto product) {
		this.id = id;
		this.type = type;
		this.quantity = quantity;
		this.stockInReason = stockInReason;
		this.stockOutReason = stockOutReason;
		this.dateTime = dateTime;
		this.user = user;
		this.product = product;
	}



	
	

}
