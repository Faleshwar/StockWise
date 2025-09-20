package com.stockwise.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoryDto {
	
	private long id;
	
	@NotBlank(message = "Category name is required")
	private String name;

	public CategoryDto(long id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public CategoryDto() {
		super();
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
	
	
}
