
package com.smartcart.service;

import org.springframework.stereotype.Service;

import com.smartcart.repository.ProductRepository;
import com.smartcart.repository.UserRepository;

@Service
public class DashboardService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public DashboardService(
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public long getTotalProducts() {
        return productRepository.count();
    }

    public long getTotalCustomers() {
        return userRepository.countByRole("USER");
    }
}
