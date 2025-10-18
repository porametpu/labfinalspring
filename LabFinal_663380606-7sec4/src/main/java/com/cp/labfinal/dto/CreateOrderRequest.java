package com.cp.labfinal.dto;

import lombok.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class CreateOrderRequest {
	@NotNull(message = "Customer ID cannot be null")
	private Long customerId;
	
	@NotEmpty(message = "Order must contain at least one order line")
	private List<OrderLineRequest> orderLines;
	
	
}
