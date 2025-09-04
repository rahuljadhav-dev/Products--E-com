//package com.example.products.E_Com.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PatchMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.products.E_Com.entities.Product;
//import com.example.products.E_Com.implservice.ImplProductService;
//
//@RequestMapping("/products")
//@RestController
//public class ProductController {
//
//	@Autowired
//	private ImplProductService service;
//
//	@PostMapping("/save")
//	public Product saveProduct(@RequestBody Product product) {
//		return service.saveProduct(product);
//	}
//
//	@GetMapping("/showAll")
//	public List<Product> getProducts() {
//		return service.getAllProducts();
//	}
//
//	@GetMapping("/show/{id}")
//	public Product showProductById(@PathVariable("id") Long id) {
//		return service.getProductById(id);
//	}
//	
//
//	@GetMapping("/show/morethan/{price}")
//	public List<Product> saveProduct(@PathVariable("price") Long price) {
//		return service.productsGreaterThanPrice(price);
//	}
//	
//	@PatchMapping("/update/product/{id}")
//	public Product updateProduct(@PathVariable("id") Long id,@RequestBody Product product) {
//		return service.updateProducts(id, product);
//	}
//	
//	@DeleteMapping("/delete/product/{id}")
//	public String removeProduct(@PathVariable("id") Long id) {
//		return service.deleteProduct(id);
//	}
//	
//	
//
//}
