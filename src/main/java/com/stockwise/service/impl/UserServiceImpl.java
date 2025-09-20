package com.stockwise.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.stockwise.constant.Role;
import com.stockwise.dto.UserDto;
import com.stockwise.model.User;
import com.stockwise.repository.UserRepository;
import com.stockwise.response.Response;
import com.stockwise.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	private final PasswordEncoder encoder;

	public UserServiceImpl(UserRepository userRepository, PasswordEncoder encoder) {
		this.userRepository = userRepository;
		this.encoder = encoder;
	}

	
	public UserDto entityToDto(User user) {
		return new UserDto(user.getId(), user.getName(), user.getEmail(), user.getPassword(), user.getRole());
	}
	
	public User dtoToEntity(UserDto userDto) {
		return new User(userDto.getId(), userDto.getName(), userDto.getEmail(), userDto.getPassword(), userDto.getRole(), null);
	}
	
	@Override
	public Response registerUser(UserDto userDto) {
		Optional<User> optionalUser = userRepository.findByEmail(userDto.getEmail());
		if (optionalUser.isPresent()) {
			return new Response("You have already registered", "error");
		}
		User user = new User();
		user.setEmail(userDto.getEmail());
		user.setName(userDto.getName());
		user.setPassword(encoder.encode(userDto.getPassword()));
		userRepository.save(user);
		return new Response("Registration is completed please login now", "success");
	}


	@Override
	public List<UserDto> findAllUsers() {
		return userRepository.findAll().stream().map(this::entityToDto).collect(Collectors.toList());
	}


	@Override
	public List<UserDto> findByNameStartingWith(String name) {
		return userRepository.findByNameStartingWith(name).stream().map(this::entityToDto).collect(Collectors.toList());
	}


	@Override
	public List<UserDto> findByRole(String role) {
		return userRepository.findByRole(Role.valueOf("ROLE_"+role.toUpperCase())).stream().map(this::entityToDto).collect(Collectors.toList());
	}


	@Override
	public UserDto findByEmail(String email) {
		Optional<User> user= userRepository.findByEmail(email);
		if(user.get() == null) {
			throw new UsernameNotFoundException("User not found with email: "+email);
		}
		return entityToDto(user.get());
	}

}
