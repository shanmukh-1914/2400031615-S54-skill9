package com.klu.mvcdemo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.mvcdemo.entity.Product;
import com.klu.mvcdemo.exception.ProductNotFoundException;
import com.klu.mvcdemo.service.ProductServiceImpl;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
	ProductServiceImpl impl;
	@PostMapping
	public String createProduct(@RequestBody Product p) {
		impl.saveProduct(p);
		return "Product is Created";
	}
	@GetMapping("/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable Long id){
		Product product=impl.getProductById(id);
		return ResponseEntity.ok(product);
	}
	
	@GetMapping
	public List<Product> getAllProducts(){
		return impl.getAllProducts();
	}
	
	@PutMapping("/{id}")
	public Product updateRecord(@PathVariable Long id, @RequestBody Product p) {
		return impl.updateProduct(id, p);
	}
	
	@DeleteMapping("/{id}")
	public void deleteRecord(@PathVariable Long id) {
		impl.deleteProduct(id);
	}
	
	@GetMapping("/category/{category}")
	public List<Product> getCategoryProducts(@PathVariable String category){
		return impl.findByCategory(category);
	}
	
	@GetMapping("/name/{name}")
	public ResponseEntity<Product> getProductName(@PathVariable String name) {
		Product product=impl.findByName(name);
		return ResponseEntity.ok(product);
	}
	
	@GetMapping("/price/{price}")
	public List<Product> getProductGreaterThan(@PathVariable double price){
		return impl.findByPriceGreaterThan(price);
	}
	
	@GetMapping("/between")
	public List<Product> getByPriceBetween(@RequestParam double price1,@RequestParam double price2){
		return impl.findByPriceBetween(price1, price2);
	}
	
	@GetMapping("/namelike/{name}")
	public List<Product> getByNameLike(@PathVariable String name){
		return impl.findByNameLike(name);
	}
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<String> handleProductNotFound(ProductNotFoundException e){
		return new ResponseEntity<String>(e.getMessage(),HttpStatus.NOT_FOUND);
	}
}