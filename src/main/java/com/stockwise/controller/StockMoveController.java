package com.stockwise.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.stockwise.constant.MovementType;
import com.stockwise.constant.StockInReason;
import com.stockwise.constant.StockOutReason;
import com.stockwise.dto.ProductDto;
import com.stockwise.dto.StockMoveDto;
import com.stockwise.exception.InSufficientQuantityException;
import com.stockwise.service.ProductService;
import com.stockwise.service.StockMoveService;

import jakarta.validation.Valid;

@Controller
public class StockMoveController {

	private final StockMoveService stockMoveService;
	private final ProductService productService;

	public StockMoveController(StockMoveService stockMoveService, ProductService productService) {
		this.stockMoveService = stockMoveService;
		this.productService = productService;
	}

	// StockMove list
	@GetMapping("/admin/stock-move")
	public String stockMoveList(Model model, @RequestParam(required = false) String productName, @RequestParam(required = false) Integer movementType,
			@RequestParam(required = false) String startDate, @RequestParam(required = false) String endDate) {
		
		List<StockMoveDto> stockMoves;
		if(productName != null && !productName.isBlank()) {
			stockMoves = stockMoveService.findStockByProduct(productName);
		}else if(movementType != null && movementType >= 0 && movementType < 2) {
			stockMoves = stockMoveService.findStockMoveByMovementType(MovementType.values()[movementType]);
			
		}else if(startDate != null && !startDate.isBlank() && endDate != null && !endDate.isBlank()) {
			startDate += "T00:00:00";
			endDate += "T00:00:00";
			stockMoves = stockMoveService.findByDateBetween(startDate, endDate);
		}
		else {
			stockMoves = stockMoveService.getAllStockMove();
		}
		
		model.addAttribute("stockMoves", stockMoves);
		return "/admin/stock-move-list.html";
	}
	
	
	@PostMapping("/product/in/process/{id}")
	public String inStockProcess( @Valid @ModelAttribute("stockMove") StockMoveDto stockMoveDto, BindingResult result, 
			@PathVariable long id, Model model, RedirectAttributes redirectAttributes){
		if(result.hasErrors() && !result.getAllErrors().get(0).getDefaultMessage().contains("Stock out")) {
			StockInReason reasons[] = StockInReason.values();
			ProductDto productDto = productService.getProductById(id);
			model.addAttribute("product", productDto);
			model.addAttribute("reasons", reasons);
			return "/user/stock_in";
		}
		String msg = "Stock in success";
		redirectAttributes.addFlashAttribute("msg", msg);
		stockMoveService.addInStock(stockMoveDto, id);
		return "redirect:/product/in/"+id;
	}
	
	// Stock in process
		@GetMapping("/product/in/{id}")
		public String inStock(Model model, @PathVariable long id) {
			StockInReason reasons[] = StockInReason.values();
			ProductDto productDto = productService.getProductById(id);
			StockMoveDto stockMoveDto = new StockMoveDto();
			model.addAttribute("product", productDto);
			model.addAttribute("stockMove", stockMoveDto);
			model.addAttribute("reasons", reasons);
			return "/user/stock_in";
		}
		
		// Stock out process
		@PostMapping("/product/outprocess/{id}")
		public String outStockProcess( @Valid @ModelAttribute("stockMove") StockMoveDto stockMoveDto,
				BindingResult result, @PathVariable long id, Model model, RedirectAttributes redirectAttributes){
			
			if(result.hasErrors() && !result.getAllErrors().get(0).getDefaultMessage().contains("Stock in")) {
			
				StockOutReason reasons[] = StockOutReason.values();
				ProductDto productDto = productService.getProductById(id);
				model.addAttribute("product", productDto);
				model.addAttribute("reasons", reasons);
				return "/user/stock_out";
			}
			
			try {
				stockMoveService.addOutStock(stockMoveDto, id);
			}catch(InSufficientQuantityException ex) {
				StockOutReason reasons[] = StockOutReason.values();
				ProductDto productDto = productService.getProductById(id);
				model.addAttribute("product", productDto);
				model.addAttribute("reasons", reasons);
				model.addAttribute("errorMessage", ex.getMessage());
				return "/user/stock_out";
			}
			
			String msg = "Stock out success";
			redirectAttributes.addFlashAttribute("msg", msg);
			
			return "redirect:/product/out/"+id;
		}
		
		
		@GetMapping("/product/out/{id}")
		public String outStock(Model model, @PathVariable long id) {
			StockOutReason reasons[] = StockOutReason.values();
			StockMoveDto stockMoveDto = new StockMoveDto();
			ProductDto productDto = productService.getProductById(id);
			model.addAttribute("product", productDto);
			model.addAttribute("stockMove", stockMoveDto);
			model.addAttribute("reasons", reasons);
			return "/user/stock_out";
		}
		
}
