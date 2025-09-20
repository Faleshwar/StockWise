package com.stockwise.controller;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.stockwise.dto.UserDto;
import com.stockwise.service.UserService;

@Controller
class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
	
	@GetMapping("/admin/user-list")
	public String userList(Model model, @RequestParam(required = false) String name, @RequestParam(required = false) String role) {
		List<UserDto> list;
		if(name != null && !name.isBlank()) {
			list = userService.findByNameStartingWith(name);
		}else if(role != null && !role.isBlank()) {
			list = userService.findByRole(role);
		}else {
			list = userService.findAllUsers();
		}
		model.addAttribute("users", list);
		return "/admin/user-list";
	}
	
	@GetMapping("/profile")
	public String profilePage(Model model) {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		UserDto user= userService.findByEmail(email);
		model.addAttribute("user", user);
		return "/profile/profile";
	}
}
