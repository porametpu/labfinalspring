package com.cp.labfinal.controller;

import com.cp.labfinal.entity.Order;
import com.cp.labfinal.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@RestController
@RequestMapping("/api/orders")
public class OrderController {
	@Autowired
	private OrderService orderService;
	
	@GetMapping
	public List<Order> getAll(){
		return orderService.getAllOrders();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Order> getById(@PathVariable Long id){
		return orderService.getOrderById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	@PostMapping
	public ResponseEntity<Order> create(@RequestBody Order order) {
		return ResponseEntity.ok(orderService.createOrder(order));	
	}
	@PutMapping("/{id}")
	public ResponseEntity<Order> update(@PathVariable Long id, @RequestBody Order orderDetails){
		return ResponseEntity.ok(orderService.updateOrder(id, orderDetails));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		orderService.deleteOrder(id);
		return ResponseEntity.noContent().build();
	}
}
