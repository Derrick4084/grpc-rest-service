package com.derocode.grpc_rest_service.http.shipping;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentHttpResponse {
    private Integer id;
    private Integer orderId;
    private String status;
    private String trackingNumber;
    private String shippingMethod;
    private String carrier;
    private String shippedAt;
    private String estimatedDeliveryDate;
    private String deliveredAt;
    private String recipientName;
    private String addressLine1;
    private String city;
    private String state;
    private String postalCode;
}
