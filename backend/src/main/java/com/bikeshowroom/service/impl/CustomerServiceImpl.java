package com.bikeshowroom.service.impl;

import com.bikeshowroom.dto.CustomerDto;
import com.bikeshowroom.model.Customer;
import com.bikeshowroom.model.User;
import com.bikeshowroom.repository.CustomerRepository;
import com.bikeshowroom.service.CustomerService;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerDto getCurrentCustomer(User user) {
        Customer customer = customerRepository.findByEmail(user.getEmail())
            .orElseThrow(() -> new RuntimeException("Customer not found"));
        CustomerDto dto = new CustomerDto();
        dto.setCustomerId(customer.getCustomerId());
        dto.setName(customer.getName());
        dto.setPhone(customer.getPhone());
        dto.setEmail(customer.getEmail());
        dto.setAddress(customer.getAddress());
        return dto;
    }
}
