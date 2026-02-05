package com.derocode.grpc_rest_service.http;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderHttpResponse {
    private Integer orderId;
    private String reference;
    private Double totalAmount;
    private String paymentMethod;
    private String customerId;
    private String orderDate;
}
