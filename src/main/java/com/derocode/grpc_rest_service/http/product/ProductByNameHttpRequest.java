package com.derocode.grpc_rest_service.http.product;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductByNameHttpRequest {
    private String productName;
}
