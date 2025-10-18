package com.cp.labfinal.service;

import com.cp.labfinal.entity.Order;
import com.cp.labfinal.entity.OrderLine;
import com.cp.labfinal.entity.Customer;
import com.cp.labfinal.entity.Product;
import com.cp.labfinal.repository.OrderRepository;
import com.cp.labfinal.repository.CustomerRepository;
import com.cp.labfinal.repository.ProductRepository;
import com.cp.labfinal.repository.OrderLineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service

public class OrderService {
	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private CustomerRepository customerRepository;
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private OrderLineRepository orderLineRepository;
	
	public List<Order> getAllOrders() {
		return orderRepository.findAll();
	}
	public Optional<Order> getOrderById(Long id) {
		return orderRepository.findById(id);
	}
	public Order createOrder(Order order) {
		if(order.getCustomer() != null && order.getCustomer().getId() != null) {
			Customer customer = customerRepository.findById(order.getCustomer().getId())
					.orElseThrow(() -> new RuntimeException("Customer not found with id " + order.getCustomer().getId()));
			order.setCustomer(customer);
		}
		for(OrderLine line : order.getOrderLines()) {
			if(line.getProduct() != null && line.getProduct().getId() != null) {
				Product product = productRepository.findById(line.getProduct().getId())
						.orElseThrow(() -> new RuntimeException("Product not found with id " + line.getProduct().getId()));
				line.setProduct(product);
				line.setOrder(order);
			}
		}
		return orderRepository.save(order);
	}
	public Order updateOrder(Long id, Order updated) {
		Order existing = orderRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Order not found with id " + id));
		existing.setOrderDate(updated.getOrderDate());
		existing.setCustomer(updated.getCustomer());
		existing.getOrderLines();
		return orderRepository.save(existing);
	}
	
	public void deleteOrder(Long id) {
		orderRepository.deleteById(id);
	}
}
