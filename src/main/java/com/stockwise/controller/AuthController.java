package com.stockwise.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.stockwise.dto.UserDto;
import com.stockwise.response.Response;
import com.stockwise.service.UserService;

@Controller
public class AuthController {

	
	private final UserService userService;
	
	
	public AuthController(UserService userService) {
		this.userService = userService;
	}
	

	@GetMapping("/login")
	public String login(Authentication authentication) {
		if(authentication !=null) {
			return "redirect:/";
		}
		return "/auth/login";
	}
	
	@GetMapping("/register")
	public String register(Model model, Authentication authentication) {

		if(authentication !=null) {
			return "redirect:/";
		}
		UserDto userDto = new UserDto();
		model.addAttribute("user", userDto);
		return "/auth/register";
	}
	
	@PostMapping("/registerProcess")
	public String registerProcess(@ModelAttribute("user") UserDto userDto, RedirectAttributes ra) {
		Response response= userService.registerUser(userDto);
		ra.addFlashAttribute("res", response);
		return "redirect:/register";
	}
	
	@PostMapping("/loginProcess")
	public String loginProcess() {
		return "redirect:/";
	}
}
