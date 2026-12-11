package com.bikeshowroom.controller;

import com.bikeshowroom.dto.JwtResponse;
import com.bikeshowroom.dto.LoginRequest;
import com.bikeshowroom.dto.RegisterRequest;
import com.bikeshowroom.model.Customer;
import com.bikeshowroom.model.Role;
import com.bikeshowroom.model.User;
import com.bikeshowroom.repository.CustomerRepository;
import com.bikeshowroom.repository.RoleRepository;
import com.bikeshowroom.repository.UserRepository;
import com.bikeshowroom.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtService jwtService,
                          UserRepository userRepository,
                          RoleRepository roleRepository,
                          CustomerRepository customerRepository,
                          PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public JwtResponse login(@Valid @RequestBody LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        String token = jwtService.generateToken(request.getUsername());

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        String role = user.getRoles().stream().findFirst().map(Role::getName).orElse("CUSTOMER");
        JwtResponse response = new JwtResponse();
        response.setToken(token);
        response.setUsername(user.getUsername());
        response.setRole(role);
        return response;
    }

    @PostMapping("/register")
    public JwtResponse register(@Valid @RequestBody RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository.findByName(request.getRole())
            .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Collections.singleton(role));

        user = userRepository.save(user);

        if ("CUSTOMER".equalsIgnoreCase(request.getRole())) {
            Customer customer = new Customer();
            customer.setName(request.getName());
            customer.setEmail(request.getEmail());
            customer.setPhone("NA");
            customer.setAddress("");
            customer.setUser(user);
            customerRepository.save(customer);
        }

        String token = jwtService.generateToken(user.getUsername());
        JwtResponse response = new JwtResponse();
        response.setToken(token);
        response.setUsername(user.getUsername());
        response.setRole(request.getRole());
        return response;
    }
}
