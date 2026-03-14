package com.klu.mvcdemo.service;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.klu.mvcdemo.entity.Product;

public interface ProductService {
	void saveProduct(Product p);
	Product getProductById(Long id);
	List<Product> getAllProducts();
	Product updateProduct(Long id, Product p);
	void deleteProduct(Long id);
	List<Product> findByCategory(String category);
	List<Product> findByPriceGreaterThan(double price);
	Product findByName(String name);
	List<Product> findByPriceBetween(double price1,double price2);
	List<Product> findByNameLike(@Param("name") String name);
}
