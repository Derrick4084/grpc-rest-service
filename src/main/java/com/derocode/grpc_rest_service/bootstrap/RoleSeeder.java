package com.derocode.grpc_rest_service.bootstrap;


import com.derocode.grpc_rest_service.models.Role;
import com.derocode.grpc_rest_service.models.RoleEnum;
import com.derocode.grpc_rest_service.models.User;
import com.derocode.grpc_rest_service.repository.RoleRepository;
import com.derocode.grpc_rest_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.apachecommons.CommonsLog;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.dialect.lock.OptimisticEntityLockException;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

@CommonsLog
@Component
@RequiredArgsConstructor
public class RoleSeeder implements ApplicationRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    @Override
    public void run(ApplicationArguments args) throws Exception {

//        this.loadRoles();
        this.loadUser();

    }

    private void loadUser () {

        if(userRepository.findByEmail("admin@example.com").isPresent()) {
            log.info("Admin user already exists");
            return;
        }
        Role role = roleRepository.getRoleByName(RoleEnum.USER).orElseGet(
                () -> {
                    log.warn("ADMIN role not found. Falling back to USER role");
                    return roleRepository.getRoleByName(RoleEnum.USER)
                            .orElseThrow(() ->
                                    new IllegalStateException("USER role not found"));
                }
        );
        User user = User.builder()
                .firstName("Admin")
                .lastName("Admin")
                .email("admin@example.com")
                .password(encoder.encode("abc123"))
                .role(role)
                .build();

        try {
            userRepository.save(user);
        } catch (IllegalArgumentException | OptimisticLockingFailureException e) {
            log.warn("There was a problem saving Admin user" + e.getMessage());
        }

        log.info("Admin user seeded successfully");
    }


//    private void loadRoles() {
//        RoleEnum[] roleNames = new RoleEnum[] { RoleEnum.USER, RoleEnum.ADMIN, RoleEnum.OWNER };
//        Map<RoleEnum, String> roleDescriptionMap = Map.of(
//                RoleEnum.USER, "can access the authenticated user details for Default user",
//                RoleEnum.ADMIN, "can access authenticated user details and list all users for administrator",
//                RoleEnum.OWNER, "has access to all endpoints, including creating an administrator for owner"
//        );
//        Arrays.stream(roleNames).forEach((roleName) -> {
//            Optional<Role> optionalRole = roleRepository.getRoleByName(roleName);
//
//            optionalRole.ifPresentOrElse(System.out::println, () -> {
//                Role roleToCreate = new Role();
//                roleToCreate.setName(roleName);
//                roleToCreate.setDescription(roleDescriptionMap.get(roleName));
//                try {
//                    roleRepository.save(roleToCreate);
//                } catch (IllegalArgumentException | OptimisticLockingFailureException e) {
//                    System.out.println("Role already exists");
//                }
//
//            });
//        });
//    }
}


