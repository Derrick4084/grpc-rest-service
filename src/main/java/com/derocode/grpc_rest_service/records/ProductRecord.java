package com.derocode.grpc_rest_service.records;

public record ProductRecord(
    Integer id,
    String name,
    String description,
    Double availableQuantity,
    Double price,
    Integer categoryId,
    String categoryName
) {
}
