package com.microservices.cart_service.Service;

import com.microservices.cart_service.Dto.CartDto;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface CartService {
    CartDto addToCart(CartDto dto);

    List<CartDto> getCartByUser(Long userId);

    ResponseEntity<Map<String, String>> removeItem(Long id);

    String clearCart(Long userId);
}
