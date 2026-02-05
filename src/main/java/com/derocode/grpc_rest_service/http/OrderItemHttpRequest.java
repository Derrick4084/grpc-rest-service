package com.derocode.grpc_rest_service.http;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemHttpRequest {
    private Integer id;
    private Integer quantity;
}
