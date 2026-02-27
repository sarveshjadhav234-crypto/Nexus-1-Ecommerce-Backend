package com.nexus.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nexus.ecommerce.model.Product;
import com.nexus.ecommerce.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
	private ProductRepository productrepo;
	
	@GetMapping("/search")
	public List<Product> searchProducts(@RequestParam String name) {
	    return productrepo.findByNameContainingIgnoreCase(name);
	}
	// Get all products
    @GetMapping("/listofproduct")
    public List<Product> getAllProducts() {
        return productrepo.findAll();
    }

    // Add a new product
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productrepo.save(product);
    }
}
