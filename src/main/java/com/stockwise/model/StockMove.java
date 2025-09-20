package com.stockwise.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.stockwise.constant.MovementType;
import com.stockwise.constant.StockInReason;
import com.stockwise.constant.StockOutReason;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock_move")
public class StockMove {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Enumerated(EnumType.STRING)
	private MovementType type;
	
	private int quantity;
	
	@Enumerated(EnumType.STRING)
	private StockInReason stockInReason;
	
	@Enumerated(EnumType.STRING)
	private StockOutReason stockOutReason;
	
	@CreationTimestamp
	private LocalDateTime dateTime;
	
	@ManyToOne
	private User user;
	
	@ManyToOne
	private Product product;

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

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public StockMove() {
		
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

	public StockMove(long id, MovementType type, int quantity, StockInReason stockInReason,
			StockOutReason stockOutReason, LocalDateTime dateTime, User user, Product product) {
	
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
