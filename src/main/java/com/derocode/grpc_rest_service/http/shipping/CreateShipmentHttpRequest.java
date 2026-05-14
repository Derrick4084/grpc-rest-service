package com.derocode.grpc_rest_service.http.shipping;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateShipmentHttpRequest {
    private Long orderId;
    private Long customerId;
    private String shippingMethod;
    private String carrier;
}
