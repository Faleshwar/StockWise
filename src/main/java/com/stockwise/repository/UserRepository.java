package com.stockwise.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stockwise.model.User;
import com.stockwise.constant.Role;


public interface UserRepository extends JpaRepository<User, Long>{

	Optional<User> findByEmail(String email);
	
	List<User> findByNameStartingWith(String name);
	
	List<User> findByRole(Role role);
}
