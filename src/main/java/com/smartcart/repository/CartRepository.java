
package com.smartcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartcart.entity.CartItem;

public interface CartRepository extends JpaRepository<CartItem, Long> {

}
