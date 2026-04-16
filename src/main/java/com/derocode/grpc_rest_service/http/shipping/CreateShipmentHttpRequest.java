package com.derocode.grpc_rest_service.http.shipping;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateShipmentHttpRequest {
    private Integer orderId;
    private String customerId;
    private String shippingMethod;
    private String carrier;
}
