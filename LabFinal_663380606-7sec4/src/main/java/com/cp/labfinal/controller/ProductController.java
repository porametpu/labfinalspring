package com.cp.labfinal.controller;

import com.cp.labfinal.entity.Product;
import com.cp.labfinal.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/products")
public class ProductController {
	@Autowired
	private ProductService productService;
	@GetMapping
	public List<Product> getAll(){
		return productService.getAllProducts();
	}
	@GetMapping("/{id}")
	public ResponseEntity<Product> getById(@PathVariable Long id){
		return productService.getProductById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	@PostMapping
	public ResponseEntity<Product> create(@RequestBody Product product) {
		return ResponseEntity.ok(productService.createProduct(product));	
		}
	@PutMapping("/{id}")
	public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product productDetails){
		return ResponseEntity.ok(productService.updateProduct(id, productDetails));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		productService.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}
}
