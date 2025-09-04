package com.example.products.E_Com.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.products.E_Com.entities.Product;

@Service
public interface ProductService {
	
	public List<Product> productsGreaterThanPrice(Long price);
	public Product saveProduct(Product product);
	public List<Product> getAllProducts();
	public Product getProductById(Long id);
	public Product updateProducts(Long id,Product product);
	public String deleteProduct(Long id);
	

}
