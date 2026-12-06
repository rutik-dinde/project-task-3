
package com.smartcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartcart.entity.Product;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

}
