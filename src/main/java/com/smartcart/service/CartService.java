
package com.smartcart.service;

import org.springframework.stereotype.Service;

import com.smartcart.entity.CartItem;
import com.smartcart.entity.Product;
import com.smartcart.repository.CartRepository;
import com.smartcart.repository.ProductRepository;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository,
                       ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public CartItem addToCart(Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                    new RuntimeException("Product not found"));

        CartItem item = new CartItem();

        item.setProductId(product.getId());
        item.setProductName(product.getName());
        item.setPrice(product.getPrice());
        item.setQuantity(1);

        return cartRepository.save(item);
    }
}
