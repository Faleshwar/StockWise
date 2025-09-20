package com.stockwise.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.stockwise.model.Category;


public interface CategoryRepository extends JpaRepository<Category, Long>{

	Optional<Category> findByName(String name);
	
	@Query("SELECT COUNT(c.name) FROM Category c")
	Integer getTotalCategory();

}
