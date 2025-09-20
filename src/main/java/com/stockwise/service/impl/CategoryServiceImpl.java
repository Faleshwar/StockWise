package com.stockwise.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.stockwise.dto.CategoryDto;
import com.stockwise.exception.CategoryException;
import com.stockwise.model.Category;
import com.stockwise.repository.CategoryRepository;
import com.stockwise.service.CategoryService;


@Service
public class CategoryServiceImpl implements CategoryService{
	
	
	private final CategoryRepository categoryRepository;
	
	public CategoryDto entityToDto(Category category) {
		return new CategoryDto(category.getId(), category.getName());
	}
	

	public CategoryServiceImpl(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	@Override
	public CategoryDto addCategory(CategoryDto categoryDto) throws CategoryException {
		
		Optional<Category> catOptional= categoryRepository.findByName(categoryDto.getName());
		if(catOptional.isPresent()) {
			throw new CategoryException("Category is already exist with name "+categoryDto.getName());
		}
		Category category = new Category();
		category.setName(categoryDto.getName());
		Category savedCategory = categoryRepository.save(category);
		return new CategoryDto(savedCategory.getId(), savedCategory.getName());
	}

	@Override
	public void deleteCategory(long categoryId) throws CategoryException {
		Category category = categoryRepository.findById(categoryId).orElseThrow(()->new CategoryException("Category not found with id "+categoryId));
		categoryRepository.delete(category);
		System.out.println("Category with id "+categoryId+" is deleted");
	}
	
	@Override
	public List<CategoryDto> getAllCategories() {
		List<Category> categories = categoryRepository.findAll();
		return categories.stream().map(this::entityToDto).toList();
	}


	@Override
	public Integer getTotalCategories() {
		return categoryRepository.getTotalCategory();
	}

}
