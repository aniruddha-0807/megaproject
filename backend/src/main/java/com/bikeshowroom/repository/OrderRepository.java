package com.bikeshowroom.repository;

import com.bikeshowroom.model.Order;
import com.bikeshowroom.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer(Customer customer);
}
