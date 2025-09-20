package com.stockwise.service;

import java.util.List;

import com.stockwise.dto.UserDto;
import com.stockwise.response.Response;

public interface UserService {

	Response registerUser(UserDto userDto);
	
	UserDto findByEmail(String email);
	
	List<UserDto> findAllUsers();
	
	List<UserDto> findByNameStartingWith(String name);
	
	List<UserDto> findByRole(String role);
}
