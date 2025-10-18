package com.cp.labfinal.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cp.labfinal.entity.Customer;
import com.cp.labfinal.repository.CustomerRepository;


@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	public List<Customer> getAllCustomers() {
		return customerRepository.findAll();
	}
	
	public Optional<Customer> getCustomerById(Long id) {
		return customerRepository.findById(id);
	}
	
	public Customer createCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	
	public Customer updateCustomer(Long id, Customer customerDetails) {
		Customer existing = customerRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Customer not found with id " + id));
		
		existing.setName(customerDetails.getName());
		existing.setEmail(customerDetails.getEmail());
		
		return customerRepository.save(existing);
	}
	
	public void deleteCustomer(Long id) {
		customerRepository.deleteById(id);
	}
}
