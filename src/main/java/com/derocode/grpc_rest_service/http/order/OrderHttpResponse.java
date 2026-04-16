package com.derocode.grpc_rest_service.http.order;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderHttpResponse {
    private Integer orderId;
    private String reference;
    private String status;
    private Double totalAmount;
    private String paymentMethod;
    private String customerId;
    private String orderDate;
    private List<OrderProductHttpResponse> products;
}
