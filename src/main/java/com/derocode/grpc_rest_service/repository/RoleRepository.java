package com.derocode.grpc_rest_service.repository;


import com.derocode.grpc_rest_service.models.Role;
import com.derocode.grpc_rest_service.models.RoleEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository  extends JpaRepository<Role, Long> {
    Optional<Role> getRoleByName(RoleEnum name);
}
