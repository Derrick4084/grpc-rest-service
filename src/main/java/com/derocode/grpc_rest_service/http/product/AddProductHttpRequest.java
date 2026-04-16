package com.derocode.grpc_rest_service.http.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddProductHttpRequest {
    private String name;
    private String description;
    private int availableQuantity;
    private double price;
    private String categoryName;
}
