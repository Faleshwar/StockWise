package com.stockwise.service.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.stockwise.dto.CategoryDto;
import com.stockwise.dto.ProductDto;
import com.stockwise.model.Category;
import com.stockwise.model.Product;
import com.stockwise.repository.CategoryRepository;
import com.stockwise.repository.ProductRepository;
import com.stockwise.service.ProductService;
import com.stockwise.exception.CategoryException;
import com.stockwise.exception.ProductException;

@Service
public class ProductServiceImpl implements ProductService{
	
	private final CategoryRepository categoryRepository;
	
	private final ProductRepository productRepository;
	
	
	
	public ProductServiceImpl(CategoryRepository categoryRepository, ProductRepository productRepository) {
		this.categoryRepository = categoryRepository;
		this.productRepository = productRepository;
	}
	
	
	public Product dtoToEntity(ProductDto productDto) throws CategoryException {
		String categoryName = productDto.getCategoryDto().getName();
		Category category = categoryRepository.findByName(categoryName)
				.orElseThrow(()->new CategoryException("Category not found with name "+categoryName));
		return new Product(productDto.getId(), productDto.getProductName(), productDto.getSku(), productDto.getPurchasingPrice(), productDto.getSellingPrice(), productDto.getQuantity(), productDto.getMinimumQuantity(), new ArrayList<>(), category);
	}
	
	public ProductDto entityToDto(Product product) {
		Category category = product.getCategory();
		CategoryDto categoryDto = new CategoryDto(category.getId(), category.getName());
		return new ProductDto(product.getId(), product.getProductName(), product.getSku(), product.getQuantity(), product.getPurchasingPrice(), product.getSellingPrice(), product.getMinQuantity(), categoryDto);
	}




	@Override
	public ProductDto addProduct(ProductDto productDto) throws ProductException {

		Product product = dtoToEntity(productDto);
		Optional<Product> isExist = productRepository.findByProductName(product.getProductName());
		if(isExist.isPresent()) {
			throw new ProductException("Product already exist with name "+productDto.getProductName());
		}
		Product savedProduct = productRepository.save(product);
		return entityToDto(savedProduct);
	}

	@Override
	public ProductDto getProductById(long productId) throws ProductException {
		Product product = productRepository.findById(productId).orElseThrow(()->new ProductException("Product not found with id "+productId));
		return entityToDto(product);
	}

	@Override
	public ProductDto updateProduct(long productId, ProductDto productDto) throws ProductException {
		Product product = productRepository.findById(productId).orElseThrow(()->new ProductException("Product not found with id "+productId));
		product.setProductName(productDto.getProductName());
		product.setSku(productDto.getSku());
		Category category = categoryRepository.findByName(productDto.getCategoryDto().getName()).orElseThrow(()->new CategoryException("Category not exist with name "+productDto.getCategoryDto().getName()));
		product.setCategory(category);
		product.setPurchasingPrice(productDto.getPurchasingPrice());
		product.setSellingPrice(productDto.getSellingPrice());
		product.setQuantity(productDto.getQuantity());
		product.setMinQuantity(productDto.getMinimumQuantity());
		Product updatedProduct = productRepository.save(product);
		return entityToDto(updatedProduct);
	}

	@Override
	public void deleteProductById(long productId) throws ProductException {
		Product product  = productRepository.findById(productId).orElseThrow(()->new ProductException("Product not found with id "+productId));
		productRepository.delete(product);
	}

	@Override
	public List<ProductDto> getAllProducts() {
		List<Product> products = productRepository.findAll();
		return products.stream().map(this::entityToDto).toList().stream().sorted(Comparator.comparing(ProductDto::getProductName)).toList();
	}


	@Override
	public Integer getTotalQuantiyStock() {
		
		return productRepository.getTotalQuantityInStock();
	}


	@Override
	public ProductDto getProductByName(String productName) throws ProductException {
		Product product = productRepository.findByProductNameStartingWith(productName).orElseThrow(()->new ProductException("Product not found with product name "+productName));
		return entityToDto(product);
	}


	@Override
	public List<ProductDto> filterByCategory(String categoryName) throws ProductException {
		List<Product> filterByCat = productRepository.findByCategory(categoryName);
		return filterByCat.stream().map(this::entityToDto).toList();
	}


	@Override
	public List<ProductDto> filterByMinAndMaxSellingPrice(double minPrice, double maxPrice) {
		List<Product> products = productRepository.findBySellingPriceBetween(minPrice, maxPrice);
		return products.stream().map(this::entityToDto).collect(Collectors.toList());
	}


	@Override
	public Integer getTotalProducts() {
		return productRepository.getTotalProduct();
	}


	


}
