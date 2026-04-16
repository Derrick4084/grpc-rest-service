package com.derocode.grpc_rest_service.http.shipping;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetShipmentHttpRequest {
    private Integer id;
}
