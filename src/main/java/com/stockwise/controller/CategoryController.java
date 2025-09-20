package com.stockwise.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.stockwise.dto.CategoryDto;
import com.stockwise.exception.CategoryException;
import com.stockwise.service.CategoryService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class CategoryController {

	private final CategoryService categoryService;
	
	
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping("/category-form")
	public String categoryForm(Model model) {
		CategoryDto categoryDto = new CategoryDto();
		model.addAttribute("category", categoryDto);
		return "/admin/category-form";
	}
	
	@PostMapping("/create-category")
	public String createCategory(@Valid @ModelAttribute("category") CategoryDto categoryDto, BindingResult result, RedirectAttributes redirectAttributes, Model model) throws CategoryException {
		if(result.hasErrors()) {
			return "/admin/category-form";
		}
		

		try {
			categoryService.addCategory(categoryDto);
		}catch(CategoryException ex) {
			model.addAttribute("errorMessage", ex.getMessage());
			return "/admin/category-form";
		}
		redirectAttributes.addFlashAttribute("msg", "Category created successfully");
		return "redirect:/admin/category-form";
	}
}
