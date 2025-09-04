package com.example.products.E_Com.implservice;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.products.E_Com.entities.Product;
import com.example.products.E_Com.repository.ProductRepository;
import com.example.products.E_Com.service.ProductService;

@Service
public class ImplProductService implements ProductService {
	
	@Autowired
	private ProductRepository repository;

	@Override
	public List<Product> productsGreaterThanPrice(Long price) {
		return repository.findByPriceGreaterThan(price);
	}

	@Override
	public Product saveProduct(Product product) {
		return repository.save(product);
	}

	@Override
	public List<Product> getAllProducts() {
		return repository.findAll();
	}

	@Override
	public Product getProductById(Long id) {
		return repository.findById(id).orElse(null);
	}

	@Override
	public Product updateProducts(Long id, Product product) {
	    Product existingProduct = repository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Product not found with id " + id));

	    // Only update if incoming value is not null
	    if (product.getName() != null) {
	        existingProduct.setName(product.getName());
	    }
	    if (product.getCategory() != null) {
	        existingProduct.setCategory(product.getCategory());
	    }
	    if (product.getPrice() != null) {
	        existingProduct.setPrice(product.getPrice());
	    }

	    return repository.save(existingProduct);
	}


	@Override
	public String deleteProduct(Long id) {
		Optional<Product> product=repository.findById(id);
		if(product.isPresent()) {
			repository.deleteById(id);
			return "Product Id :"+id+" Deleted";
		}else {
			return "Sorry We Couldnt find Product With Id "+id;
		}
		
	}

}
