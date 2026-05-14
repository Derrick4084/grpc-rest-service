package com.derocode.grpc_rest_service.services;


import com.derocode.grpc_rest_service.http.user.CreateUserHttpRequest;
import com.derocode.grpc_rest_service.http.user.FindUserHttpRequest;
import com.derocode.grpc_rest_service.http.user.UserHttpResponse;
import com.derocode.grpc_rest_service.mapper.UserMapperImpl;
import com.derocode.grpc_rest_service.models.Role;
import com.derocode.grpc_rest_service.models.RoleEnum;
import com.derocode.grpc_rest_service.models.User;
import com.derocode.grpc_rest_service.repository.RoleRepository;
import com.derocode.grpc_rest_service.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapperImpl userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserHttpResponse findUser(@NonNull FindUserHttpRequest request) {
        Optional<User> user = userRepository.findByEmail(request.getUsername());
        return user.map(userMapper::userToHttpResponse).orElse(null);
    }

    public UserHttpResponse addNewUser(@NonNull CreateUserHttpRequest request) {
        Optional<User> retrievedUser = userRepository.findByEmail(request.getEmail());
        if(retrievedUser.isPresent()) {
            throw new DataIntegrityViolationException("User with this email " + request.getEmail() + " already exists");
        }
        Role role = null;
        switch (request.getRole()) {
            case "USER" -> {
                Optional<Role> entity = roleRepository.getRoleByName(RoleEnum.USER);
                if (entity.isPresent()) {
                    role = entity.get();
                }
            }
            case "ADMIN" -> {
                Optional<Role> entity = roleRepository.getRoleByName(RoleEnum.ADMIN);
                if (entity.isPresent()) {
                    role = entity.get();
                }
            }
            case "OWNER" -> {
                Optional<Role> entity = roleRepository.getRoleByName(RoleEnum.OWNER);
                if (entity.isPresent()) {
                    role = entity.get();
                }
            }
            case null, default -> {
                return null;
            }
        }
        User user = userMapper.httpToUser(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);
        User savedUser = userRepository.save(user);
        return userMapper.userToHttpResponse(savedUser);
    }

    public String getData() {
        return "This is the data";
    }


    @Override
    public UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {
        Optional<User> user = userRepository.findByEmail(email);
        if(user.isEmpty()) {
            throw new UsernameNotFoundException("User with this email" + email + " not found");
        }
        return user.get();
    }
}
