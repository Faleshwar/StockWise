package com.stockwise.service;

import java.util.List;

import com.stockwise.dto.ProductDto;
import com.stockwise.exception.ProductException;

public interface ProductService {

	ProductDto addProduct(ProductDto productDto) throws ProductException;
	
	ProductDto getProductById(long productId) throws ProductException;
	
	ProductDto updateProduct(long productId, ProductDto productDto) throws ProductException;
	
	void deleteProductById(long productId) throws ProductException;
	
	List<ProductDto> getAllProducts();
	
	Integer getTotalQuantiyStock();
	
	Integer getTotalProducts();
	ProductDto getProductByName(String productName) throws ProductException;
	
	List<ProductDto> filterByCategory(String categoryName) throws ProductException;
	
	List<ProductDto> filterByMinAndMaxSellingPrice(double minPrice, double maxPrice);
}
