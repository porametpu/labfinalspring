package com.cp.labfinal.entity;

import jakarta.persistence.*;
import java.util.*;
import lombok.*;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

	private Date orderDate = new Date();
	
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
	private List<OrderLine> orderLines = new ArrayList<>();
	
	public void setCustomer(Customer customer) {
		this.customer = customer;
		
	}
	public Customer getCustomer() {
		return customer;
		
	}
	public Long getId() {
		return id;
		
	}
	public void setId(Long id) {
		this.id = id;
		
	}
	public Date getOrderDate() {
		return orderDate;
		
	}
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
		
	}
	public OrderLine[] getOrderLines() {
		return orderLines.toArray(new OrderLine[0]);
	}
	public void setOrderLines(List<OrderLine> orderLines) {
		this.orderLines = orderLines;
		
	}
	
}
