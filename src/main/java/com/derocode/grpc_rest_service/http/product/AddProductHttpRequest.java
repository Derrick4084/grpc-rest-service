package com.derocode.grpc_rest_service.http.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddProductHttpRequest {
    private String name;
    private String description;
    private Double availableQuantity;
    private BigDecimal price;
    private String categoryName;
}
