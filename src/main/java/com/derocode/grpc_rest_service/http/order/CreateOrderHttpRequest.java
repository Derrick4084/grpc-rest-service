package com.derocode.grpc_rest_service.http.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderHttpRequest {
    private String paymentMethod;
    private Long customerId;
    private List<OrderProductHttpRequest> products;
}
