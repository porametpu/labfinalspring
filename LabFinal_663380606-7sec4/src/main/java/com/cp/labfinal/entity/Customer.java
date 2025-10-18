package com.cp.labfinal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	private String email;
	
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public Long getId() {
		return id;
	}
	
	public void setName(String name) {
		this.name = name;
		
	}
	public void setEmail(String email) {
		this.email = email;
		
	}
	public void setId(Long id) {
		this.id = id;
		
	}

}
