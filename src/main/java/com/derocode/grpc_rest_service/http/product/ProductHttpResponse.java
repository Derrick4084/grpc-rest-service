package com.derocode.grpc_rest_service.http.product;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductHttpResponse {
    private Integer id;
    private String name;
    private String description;
    private Double availableQuantity;
    private Double price;
    private Integer categoryId;
    private String categoryName;
}
