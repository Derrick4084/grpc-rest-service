package com.derocode.grpc_rest_service.handlers;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GrpcStatusException extends Exception{

    private io.grpc.Status status;

    public GrpcStatusException(StatusRuntimeException e) {
        super(e.getMessage(), e);
        this.status = e.getStatus() != null ? e.getStatus() : Status.UNKNOWN;
    }

}

