package com.stockwise.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.stockwise.dto.CategoryDto;
import com.stockwise.dto.ProductDto;
import com.stockwise.exception.ProductException;
import com.stockwise.service.CategoryService;
import com.stockwise.service.ProductService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Controller
public class ProductController {



 	
	private final CategoryService categoryService;
	private final ProductService productService;
	
	private Logger logger = LoggerFactory.getLogger(ProductController.class);

	

	public ProductController(CategoryService categoryService,
			ProductService productService) {
		this.categoryService = categoryService;
		this.productService = productService;
	}

	
	@GetMapping("/dashboard")
	public String dashboard(Model model) {
		Integer totalStock = productService.getTotalQuantiyStock();
		Integer totalCategories = categoryService.getTotalCategories();
		Integer totalProducts = productService.getTotalProducts();
		model.addAttribute("totalProducts", totalProducts);
		model.addAttribute("totalCat", totalCategories);
		model.addAttribute("totalStock", totalStock);
		return "/admin/index";
	}


	@GetMapping("/admin/product-form")
	public String productForm(Model model) {
		ProductDto productDto = new ProductDto();
		List<CategoryDto> categoryDtos = categoryService.getAllCategories();
		model.addAttribute("categories", categoryDtos);
		model.addAttribute("product", productDto);
		return "/admin/product-form";
	}
	

	
	@PostMapping("/admin/create-product")
	public String createProduct(@Valid @ModelAttribute("product") ProductDto productDto, BindingResult result, RedirectAttributes redirectAttributes, Model model) throws Exception {
		String msg = null;
		if(result.hasErrors()) {
			List<CategoryDto> categoryDtos = categoryService.getAllCategories();
			model.addAttribute("categories", categoryDtos);
			return "/admin/product-form";
		}
		try {
			productService.addProduct(productDto);
			msg = "Product created successfully";
		}catch(ProductException e) {
			model.addAttribute("errorMessage", e.getMessage());
			List<CategoryDto> categoryDtos = categoryService.getAllCategories();
			model.addAttribute("categories", categoryDtos);
			return "/admin/product-form";
		}
		redirectAttributes.addFlashAttribute("msg", msg);
		return "redirect:/admin/product-form";
	}
	
	@GetMapping("/admin/product/{id}")
	public String editProduct(Model model, @PathVariable long id) {
		try {
			ProductDto productDto = productService.getProductById(id);
			List<CategoryDto> categoryDtos = categoryService.getAllCategories();
			model.addAttribute("categories", categoryDtos);
			model.addAttribute("product", productDto);
		}catch(ProductException e) {
			model.addAttribute("errorMessage", e.getMessage());
			throw new ProductException(e.getMessage());
		}
		return "/admin/product-form-update";
	}
	
	@PostMapping("/admin/product-update/{id}")
	public String editProcess(RedirectAttributes redirectAttributes, @PathVariable long id,
			@Valid @ModelAttribute("product") ProductDto productDto, BindingResult result,
			Model model)  {
		if(result.hasErrors()) {
			List<CategoryDto> categoryDtos = categoryService.getAllCategories();
			model.addAttribute("categories", categoryDtos);
			return "/admin/product-form-update";
		}
		String msg = null;
		try {
			productService.updateProduct(id, productDto);
			msg = "Product updated successfully";
		}catch(ProductException e) {
			throw new ProductException(e.getMessage());
		}
		redirectAttributes.addFlashAttribute("msg", msg);
		return "redirect:/admin/product/"+id;
	}
	
	@GetMapping("/admin/products")
	public String getAllproducts(@RequestParam(required = false) String productName, @RequestParam(required = false) String category,
			@RequestParam(required = false) Double minPrice, @RequestParam(required = false) Double maxPrice,Model model) {
		CategoryDto categoryDto = new CategoryDto();
		List<CategoryDto> categories = categoryService.getAllCategories();
		List<ProductDto> productList = null;
		if(productName != null && !productName.isBlank()) {
			try {
				ProductDto productDto = productService.getProductByName(productName);
				productList = new ArrayList<>();
				productList.add(productDto);
			}catch(Exception e) {
				logger.debug(e.getMessage());
			}
			
		}else if(category != null && !category.isBlank()) {
			try {
				productList= productService.filterByCategory(category);
			} catch (Exception e) {
				logger.debug(e.getMessage());
			}
		}else if(minPrice != null && minPrice > 0 && maxPrice != null && maxPrice > 0 && maxPrice > minPrice) {
			productList = productService.filterByMinAndMaxSellingPrice(minPrice, maxPrice);
		}else {
			productList = productService.getAllProducts();
		}
		model.addAttribute("filterCategory", categoryDto);
		model.addAttribute("productlist", productList);
		model.addAttribute("categories", categories);
		return "/admin/product-view";
	}
	
	@GetMapping("/admin/products/{id}")
	public String deleteProduct(RedirectAttributes redirectAttributes, @PathVariable long id) {
		String msg = null;
//		System.out.println("Product Id: "+id);
		try {
			productService.deleteProductById(id);
			msg = "Product deleted successfully";
		}catch(ProductException e) {
			throw new ProductException(e.getMessage());
		}
		redirectAttributes.addFlashAttribute("msg", msg);
		return "redirect:/admin/products";
	}
	
	
	
	
	// For user list views
	@PreAuthorize("hasAnyRole('ROLE_USER', 'ROLE_ADMIN')")
	@GetMapping("/products/list")
	public String listProduct(Model model) {
		List<ProductDto> list = productService.getAllProducts();
		model.addAttribute("products", list);
		return "/user/list";
	}	
	
	
	// Stock summary reports
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/admin/stock-report")
	public String stockSummaryReports(Model model) {
		List<ProductDto> list = productService.getAllProducts();
		model.addAttribute("productlist", list);
		return "/admin/stock-report";
	}
	
	// Stock summary report export csv
	
	@GetMapping("/admin/export/stock_summary")
	public void stockExportCSV(HttpServletResponse res) throws IOException {
		res.setContentType("text/csv");
		res.setHeader("Content-Disposition", "attachment; filename=stock_summary.csv");
		PrintWriter writer = res.getWriter();
		writer.println("S.N, Product Name,  SKU, Category, Purchasing Price, Selling Price, Quantity, Total Stock Value");
		List<ProductDto> products = productService.getAllProducts();
		int i = 1;
		for(ProductDto p: products) {
			writer.println(i+", "+p.getProductName()+", "+p.getSku()+", "+p.getCategoryDto().getName()+", "+p.getPurchasingPrice()+", "+p.getSellingPrice()+", "
					+p.getQuantity()+", "+(p.getQuantity()*p.getPurchasingPrice()));
			i++;
		}
		
		writer.flush();
		writer.close();
		
	}
	
	// Export stock summary as excel
	@GetMapping("/admin/export/stock_summaryexcel")
	public void stockReportExportAsExcel(HttpServletResponse res) throws IOException {
		res.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		res.setHeader("Content-Disposition", "attachment; filename=stock_summary.xlsx");
		List<ProductDto> products = productService.getAllProducts();
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Stock Summary Report");
		
		Row headRow = sheet.createRow(0);
		headRow.createCell(0).setCellValue("S.N.");
		headRow.createCell(1).setCellValue("Product Name");
		headRow.createCell(2).setCellValue("SKU");
		headRow.createCell(3).setCellValue("Category");
		headRow.createCell(4).setCellValue("Purchasing Price");
		headRow.createCell(5).setCellValue("Selling Price");
		headRow.createCell(6).setCellValue("Quantity");
		headRow.createCell(7).setCellValue("Total Stock Value");
		
		int rowInd = 1;
		for(ProductDto p: products) {
			Row row = sheet.createRow(rowInd);
			row.createCell(0).setCellValue(rowInd);
			row.createCell(1).setCellValue(p.getProductName());
			row.createCell(2).setCellValue(p.getSku());
			row.createCell(3).setCellValue(p.getCategoryDto().getName());
			row.createCell(4).setCellValue(p.getPurchasingPrice());
			row.createCell(5).setCellValue(p.getSellingPrice());
			row.createCell(6).setCellValue(p.getQuantity());
			row.createCell(7).setCellValue(p.getQuantity()*p.getPurchasingPrice());
			rowInd++;
		}
		
		workbook.write(res.getOutputStream());
		workbook.close();
	}
	

}
