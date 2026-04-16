package com.derocode.grpc_rest_service.http.order;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderProductHttpResponse {

    private String name;
    private Double price;
    private Double quantity;

}
