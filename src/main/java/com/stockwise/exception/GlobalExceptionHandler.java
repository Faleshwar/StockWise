package com.stockwise.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	

	@ExceptionHandler(Exception.class)
	public String handleGenericException(Exception ex, Model model) {
		model.addAttribute("errorMessage", "Something went wrong: "+ex.getMessage());
		return "/error/custom-error";
	}

}
