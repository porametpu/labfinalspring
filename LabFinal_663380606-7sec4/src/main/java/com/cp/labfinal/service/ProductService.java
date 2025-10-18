package com.cp.labfinal.service;

import com.cp.labfinal.entity.Product;
import com.cp.labfinal.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}
	
	public Optional<Product> getProductById(Long id) {
		return productRepository.findById(id);
	}
	
	public Product createProduct(Product product) {
		return productRepository.save(product);
	}
	
	public Product updateProduct(Long id, Product productDetails) {
		Product existing = productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with id " + id));
		existing.setName(productDetails.getName());
		existing.setPrice(productDetails.getPrice());
		existing.setStock(productDetails.getStock());
		return productRepository.save(existing);
	}
	public void deleteProduct(Long id) {
		productRepository.deleteById(id);
	}

}
