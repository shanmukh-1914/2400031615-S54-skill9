package com.klu.mvcdemo.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.mvcdemo.entity.Product;
import com.klu.mvcdemo.exception.ProductNotFoundException;
import com.klu.mvcdemo.repo.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	ProductRepo productRepo;
	
	@Override
	public void saveProduct(Product p) {
		// TODO Auto-generated method stub
		productRepo.save(p);
	}

	@Override
	public Product getProductById(Long id) {
		// TODO Auto-generated method stub
		Optional<Product> product = productRepo.findById(id);
		return product.orElseThrow(()-> new ProductNotFoundException("'"+id+"'"+" Product Not Found"));
	}

	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepo.findAll();
	}

	@Override
	public Product updateProduct(Long id, Product p) {
		// TODO Auto-generated method stub
		Product existing = getProductById(id);
		if(existing!=null) {
			existing.setName(p.getName());
			existing.setCategory(p.getCategory());
			existing.setPrice(p.getPrice());
			existing.setQuantity(p.getQuantity());
			return productRepo.save(existing);
		}
		return null;
	}

	@Override
	public void deleteProduct(Long id) {
		// TODO Auto-generated method stub
		productRepo.deleteById(id);
	}

	@Override
	public List<Product> findByCategory(String category) {
		// TODO Auto-generated method stub
		return productRepo.findByCategory(category);
	}

	@Override
	public List<Product> findByPriceGreaterThan(double price) {
		// TODO Auto-generated method stub
		return productRepo.findByPriceGreaterThan(price);
	}

	@Override
	public Product findByName(String name) {
		// TODO Auto-generated method stub
		//return productRepo.findByName(name);
		Optional<Product> product = Optional.ofNullable(productRepo.findByName(name));
		return product.orElseThrow(()-> new ProductNotFoundException("'"+name+"'" + " Product Not Found"));
	}
	
	@Override
	public List<Product> findByPriceBetween(double price1, double price2) {
		// TODO Auto-generated method stub
		return productRepo.findByPriceBetween(price1, price2);
		
	}

	@Override
	public List<Product> findByNameLike(String name) {
		// TODO Auto-generated method stub
		return productRepo.findByNameLike(name);
	}
}