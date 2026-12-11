package com.bikeshowroom.service;

import com.bikeshowroom.dto.CustomerDto;
import com.bikeshowroom.model.User;

public interface CustomerService {
    CustomerDto getCurrentCustomer(User user);
}
