package com.bikeshowroom.service;

import com.bikeshowroom.dto.OrderCreateRequest;
import com.bikeshowroom.dto.OrderDto;
import com.bikeshowroom.model.User;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(OrderCreateRequest request, User currentUser);
    List<OrderDto> getMyOrders(User currentUser);
}
