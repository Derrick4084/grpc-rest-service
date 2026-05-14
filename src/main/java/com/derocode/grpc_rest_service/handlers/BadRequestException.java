package com.derocode.grpc_rest_service.handlers;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String message) {
        super(message);
    }
}
