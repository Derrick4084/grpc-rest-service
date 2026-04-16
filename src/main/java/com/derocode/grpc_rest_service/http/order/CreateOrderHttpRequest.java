package com.derocode.grpc_rest_service.http.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderHttpRequest {
    private String reference;
    private String paymentMethod;
    private String customerId;
    private List<OrderProductHttpRequest> products;
}
