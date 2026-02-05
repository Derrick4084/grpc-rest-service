package com.derocode.grpc_rest_service.http;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddProductHttpRequest {
    private int availableQuantity;
    private String categoryName;
    private String name;
    private String description;
    private double price;
}
