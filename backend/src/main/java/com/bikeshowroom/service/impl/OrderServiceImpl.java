package com.bikeshowroom.service.impl;

import com.bikeshowroom.dto.OrderCreateRequest;
import com.bikeshowroom.dto.OrderDto;
import com.bikeshowroom.model.Bike;
import com.bikeshowroom.model.Customer;
import com.bikeshowroom.model.Order;
import com.bikeshowroom.model.User;
import com.bikeshowroom.repository.BikeRepository;
import com.bikeshowroom.repository.CustomerRepository;
import com.bikeshowroom.repository.OrderRepository;
import com.bikeshowroom.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final BikeRepository bikeRepository;
    private final CustomerRepository customerRepository;

    public OrderServiceImpl(OrderRepository orderRepository,
                            BikeRepository bikeRepository,
                            CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.bikeRepository = bikeRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public OrderDto createOrder(OrderCreateRequest request, User currentUser) {
        Customer customer = customerRepository.findByEmail(currentUser.getEmail())
            .orElseThrow(() -> new RuntimeException("Customer not found"));
        Bike bike = bikeRepository.findById(request.getBikeId())
            .orElseThrow(() -> new RuntimeException("Bike not found"));

        if (bike.getStockQuantity() == null || bike.getStockQuantity() <= 0) {
            throw new RuntimeException("Bike out of stock");
        }

        bike.setStockQuantity(bike.getStockQuantity() - 1);
        bikeRepository.save(bike);

        Order order = new Order();
        order.setCustomer(customer);
        order.setBike(bike);
        order.setBookingDate(LocalDateTime.now());
        order.setPaymentMode(request.getPaymentMode());
        order.setPaymentStatus("PENDING");
        order.setDeliveryStatus("BOOKED");
        order.setInvoiceId(UUID.randomUUID().toString());

        Order saved = orderRepository.save(order);
        return toDto(saved);
    }

    @Override
    public List<OrderDto> getMyOrders(User currentUser) {
        Customer customer = customerRepository.findByEmail(currentUser.getEmail())
            .orElseThrow(() -> new RuntimeException("Customer not found"));
        return orderRepository.findByCustomer(customer)
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    private OrderDto toDto(Order order) {
        OrderDto dto = new OrderDto();
        dto.setOrderId(order.getOrderId());
        if (order.getBike() != null) {
            dto.setBikeId(order.getBike().getBikeId());
            dto.setBikeModelName(order.getBike().getModelName());
        }
        dto.setBookingDate(order.getBookingDate());
        dto.setPaymentMode(order.getPaymentMode());
        dto.setPaymentStatus(order.getPaymentStatus());
        dto.setDeliveryStatus(order.getDeliveryStatus());
        dto.setInvoiceId(order.getInvoiceId());
        return dto;
    }
}
