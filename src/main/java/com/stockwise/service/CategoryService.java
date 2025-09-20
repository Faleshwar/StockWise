package com.stockwise.service;

import java.util.List;

import com.stockwise.dto.CategoryDto;
import com.stockwise.exception.CategoryException;

public interface CategoryService {

	CategoryDto addCategory(CategoryDto categoryDto) throws CategoryException;
	
	void deleteCategory(long categoryId) throws CategoryException;
	
	List<CategoryDto> getAllCategories();
	
	Integer getTotalCategories();
}
