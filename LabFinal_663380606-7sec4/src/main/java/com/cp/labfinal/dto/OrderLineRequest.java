package com.cp.labfinal.dto;

import lombok.*;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class OrderLineRequest {
	@NotNull(message = "Product ID cannot be null")
	private Long productId;
	
	@NotNull(message = "Quantity cannot be null")
	@Min(value = 1, message = "Quantity must be at least 1")
	private Integer quantity;
	
}
