package com.stockwise.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductDto {
	
	private long id;
	
	@NotBlank(message = "Product name is required")
	@Size(min = 5, message = "Product name must be at least 5 characters")
	private String productName;
	
	@NotBlank(message = "Sku is required")
	@Size(min = 4, message = "Sku must be at least 4 characters")
	private String sku;
	
	@NotNull(message = "Quantity is required")
	@Min(value = 1, message = "Quantity must be at least 1")
	private Integer quantity;
	
	@NotNull(message = "Purchasing price is required")
	@DecimalMin(value = "1.0", inclusive = false, message = "Purchasing price must be greater than 1.0")
	private Double purchasingPrice;
	
	@NotNull(message = "Selling Price is required")
	@DecimalMin(value = "2.0", inclusive = false, message = "Selling price must be greater than 2.0")
	private Double sellingPrice;
	
	@NotNull(message = "Minimum quantity is required")
	@Min(value = 1, message = "Minimum quantity must be at least 1")
	private Integer minimumQuantity;
	
	@NotNull(message = "Category is required")
	private CategoryDto categoryDto;

	public ProductDto(long id, String productName, String sku, Integer quantity, Double purchasingPrice,
			Double sellingPrice, Integer minimumQuantity, CategoryDto categoryDto) {
		super();
		this.id = id;
		this.productName = productName;
		this.sku = sku;
		this.quantity = quantity;
		this.purchasingPrice = purchasingPrice;
		this.sellingPrice = sellingPrice;
		this.minimumQuantity = minimumQuantity;
		this.categoryDto = categoryDto;
	}

	public ProductDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getPurchasingPrice() {
		return purchasingPrice;
	}

	public void setPurchasingPrice(Double purchasingPrice) {
		this.purchasingPrice = purchasingPrice;
	}

	public Double getSellingPrice() {
		return sellingPrice;
	}

	public void setSellingPrice(Double sellingPrice) {
		this.sellingPrice = sellingPrice;
	}

	public Integer getMinimumQuantity() {
		return minimumQuantity;
	}

	public void setMinimumQuantity(Integer minimumQuantity) {
		this.minimumQuantity = minimumQuantity;
	}

	public CategoryDto getCategoryDto() {
		return categoryDto;
	}

	public void setCategoryDto(CategoryDto categoryDto) {
		this.categoryDto = categoryDto;
	}

	@Override
	public String toString() {
		return "ProductDto [id=" + id + ", productName=" + productName + ", sku=" + sku + ", quantity=" + quantity
				+ ", purchasingPrice=" + purchasingPrice + ", sellingPrice=" + sellingPrice + ", minimumQuantity="
				+ minimumQuantity + ", categoryDto=[ id= "+categoryDto.getId() +",  name= "+categoryDto.getName() + "]]";
	}
	
	

}
