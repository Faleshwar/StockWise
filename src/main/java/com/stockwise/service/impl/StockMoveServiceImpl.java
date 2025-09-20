package com.stockwise.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.stockwise.constant.MovementType;
import com.stockwise.dto.CategoryDto;
import com.stockwise.dto.ProductDto;
import com.stockwise.dto.StockMoveDto;
import com.stockwise.dto.UserDto;
import com.stockwise.exception.InSufficientQuantityException;
import com.stockwise.exception.ProductException;
import com.stockwise.model.Category;
import com.stockwise.model.Product;
import com.stockwise.model.StockMove;
import com.stockwise.model.User;
import com.stockwise.repository.ProductRepository;
import com.stockwise.repository.StockMoveRepository;
import com.stockwise.repository.UserRepository;
import com.stockwise.service.StockMoveService;

@Service
public class StockMoveServiceImpl implements StockMoveService{
	
	private final ProductRepository productRepository;
	
	private final StockMoveRepository stockMoveRepository;
	
	private final UserRepository userRepository;
	
	
	
	public StockMoveServiceImpl(ProductRepository productRepository, StockMoveRepository stockMoveRepository,
			UserRepository userRepository) {
		super();
		this.productRepository = productRepository;
		this.stockMoveRepository = stockMoveRepository;
		this.userRepository = userRepository;
	}
	
	

	public StockMoveDto entityToDto(StockMove stockMove) {
		Product product = stockMove.getProduct();
		User user = stockMove.getUser();
		Category category = product.getCategory();
		UserDto userDto = new UserDto(user.getId(), user.getName(), user.getEmail(), user.getPassword(), user.getRole());
		ProductDto productDto = new ProductDto(product.getId(), product.getProductName(), product.getSku(), product.getQuantity(), product.getPurchasingPrice(), product.getSellingPrice(), product.getMinQuantity(), new CategoryDto(category.getId(), category.getName()));
		return new StockMoveDto(stockMove.getId(), stockMove.getType(), stockMove.getQuantity(), stockMove.getStockInReason(), stockMove.getStockOutReason(), stockMove.getDateTime(), userDto, productDto);
	}

	@Override
	public StockMoveDto addInStock(StockMoveDto stockMoveDto, long productId) throws ProductException, UsernameNotFoundException {
		Product product = productRepository.findById(productId).orElseThrow(()->new ProductException("Product not found with id "+productId));
		UserDetails userDetails =(UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		User user = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(()->new UsernameNotFoundException("User not found with email "+userDetails.getUsername()));
		StockMove stockMove = new StockMove();
		stockMove.setProduct(product);
		stockMove.setQuantity(product.getQuantity()+stockMoveDto.getQuantity());
		stockMove.setQuantity(stockMoveDto.getQuantity());
		product.setQuantity(product.getQuantity()+stockMoveDto.getQuantity());
		stockMove.setStockInReason(stockMoveDto.getStockInReason());
		stockMove.setStockOutReason(stockMoveDto.getStockOutReason());
		if(stockMoveDto.getStockInReason()!= null) {
			stockMove.setType(MovementType.STOCK_IN);
		}else {
			stockMove.setType(MovementType.STOCK_OUT);
		}
		
		stockMove.setUser(user);
		
		StockMove savedStockMove = stockMoveRepository.save(stockMove);
		return entityToDto(savedStockMove);
	}


	@Override
	public List<StockMoveDto> getAllStockMove() {
		return stockMoveRepository.findAll().stream().map(this::entityToDto).toList();
	}

	@Override
	public StockMoveDto addOutStock(StockMoveDto stockMoveDto, long productId) throws ProductException, UsernameNotFoundException {
		Product product = productRepository.findById(productId).orElseThrow(()->new ProductException("Product not found with id "+productId));
		UserDetails userDetails =(UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		User user = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(()->new UsernameNotFoundException("User not found with email "+userDetails.getUsername()));
		if(product.getQuantity() < stockMoveDto.getQuantity()) {
			throw new InSufficientQuantityException("Insufficient quantity for stock out product: "+product.getProductName());
		}
		StockMove stockMove = new StockMove();
		stockMove.setProduct(product);
		stockMove.setQuantity(stockMoveDto.getQuantity());
		
		product.setQuantity(product.getQuantity()-stockMoveDto.getQuantity());
		stockMove.setStockInReason(stockMoveDto.getStockInReason());
		stockMove.setStockOutReason(stockMoveDto.getStockOutReason());
		if(stockMoveDto.getStockInReason()!= null) {
			stockMove.setType(MovementType.STOCK_IN);
		}else {
			stockMove.setType(MovementType.STOCK_OUT);
		}
		
		stockMove.setUser(user);
		
		StockMove savedStockMove = stockMoveRepository.save(stockMove);
		return entityToDto(savedStockMove);
	}



	@Override
	public List<StockMoveDto> findStockByProduct(String productName) {
		return stockMoveRepository.findByStartingWith(productName).stream().map(this::entityToDto).collect(Collectors.toList());
	}



	@Override
	public List<StockMoveDto> findStockMoveByMovementType(MovementType movementType) {
		return stockMoveRepository.findByType(movementType).stream().map(this::entityToDto).collect(Collectors.toList());
	}



	@Override
	public List<StockMoveDto> findByDateBetween(String startDate, String endDate) {
		return stockMoveRepository.findByDateBetween(LocalDateTime.parse(startDate), LocalDateTime.parse(endDate)).stream().map(this::entityToDto).collect(Collectors.toList());
	}

}
