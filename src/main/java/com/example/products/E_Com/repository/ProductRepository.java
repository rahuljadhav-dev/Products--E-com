package com.example.products.E_Com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.products.E_Com.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

	List<Product> findByPriceGreaterThan(Long price);
}
