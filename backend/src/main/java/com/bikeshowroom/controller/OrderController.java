package com.bikeshowroom.controller;

import com.bikeshowroom.dto.OrderCreateRequest;
import com.bikeshowroom.dto.OrderDto;
import com.bikeshowroom.model.User;
import com.bikeshowroom.repository.UserRepository;
import com.bikeshowroom.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;

    public OrderController(OrderService orderService,
                           UserRepository userRepository) {
        this.orderService = orderService;
        this.userRepository = userRepository;
    }

    private User getCurrentUser(Authentication authentication) {
        String username = authentication.getName();
        return userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping
    public OrderDto createOrder(@Valid @RequestBody OrderCreateRequest request,
                                Authentication authentication) {
        User user = getCurrentUser(authentication);
        return orderService.createOrder(request, user);
    }

    @GetMapping("/my")
    public List<OrderDto> getMyOrders(Authentication authentication) {
        User user = getCurrentUser(authentication);
        return orderService.getMyOrders(user);
    }
}
