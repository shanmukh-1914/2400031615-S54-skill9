package com.klu.mvcdemo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.klu.mvcdemo.entity.Product;
import java.util.List;


@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
	List<Product> findByCategory(String category);
	
	List<Product> findByPriceGreaterThan(double price);
	
	Product findByName(String name);
	
	@Query("Select p from Product p where p.price Between :min And :max ")
	List<Product> findByPriceBetween(@Param("min") double price1,@Param("max") double price2);
	
	@Query("SELECT p FROM Product p WHERE p.name Like CONCAT('%', :name ,'%')")
	List<Product> findByNameLike(@Param("name") String name);
}
