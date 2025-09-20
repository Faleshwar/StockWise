package com.stockwise.dto;

import java.util.List;

import com.stockwise.constant.Role;

public class UserDto {

	private long id;
	
	private String name;
	
	private String email;
	
	private String password;
	
	private Role role = Role.ROLE_USER;
	
	
	private List<StockMoveDto> stockMoves;
	
	

	public List<StockMoveDto> getStockMoves() {
		return stockMoves;
	}

	public void setStockMoves(List<StockMoveDto> stockMoves) {
		this.stockMoves = stockMoves;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public UserDto(long id, String name, String email, String password, Role role) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
	}

	public UserDto() {
		
	}
	
	
}
