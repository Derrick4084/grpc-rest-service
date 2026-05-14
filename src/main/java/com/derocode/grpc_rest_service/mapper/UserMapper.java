package com.derocode.grpc_rest_service.mapper;


import com.derocode.grpc_rest_service.http.user.CreateUserHttpRequest;
import com.derocode.grpc_rest_service.http.user.UserHttpResponse;
import com.derocode.grpc_rest_service.models.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
        collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    User httpToUser (CreateUserHttpRequest request);

    @Mapping(target = "role", expression = "java(user.getRole().getName().name())")
    UserHttpResponse userToHttp (User user);


    @Mapping(target = "role", expression = "java(user.getRole().getName().name())")
    @Mapping(target = "userName", expression = "java(user.getUsername())")
    UserHttpResponse userToHttpResponse (User user);














}
