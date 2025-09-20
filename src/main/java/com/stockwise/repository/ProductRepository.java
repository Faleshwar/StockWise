package com.stockwise.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.stockwise.model.Product;
import java.util.List;



public interface ProductRepository extends JpaRepository<Product, Long>{

	Optional<Product> findByProductName(String productName);
	
	Optional<Product> findByProductNameStartingWith(String productName);
	
	@Query("SELECT SUM(p.quantity) FROM Product p")
	Integer getTotalQuantityInStock();
	
	@Query("SELECT p FROM Product p where p.category.name = :name")
	List<Product> findByCategory(@Param("name") String categoryName);
	
	List<Product> findBySellingPriceBetween(double minPrice, double maxPrice);
	
	@Query("SELECT COUNT(p) FROM Product p")
	Integer getTotalProduct();
}
