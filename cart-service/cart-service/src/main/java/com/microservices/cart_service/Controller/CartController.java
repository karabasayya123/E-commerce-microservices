package com.microservices.cart_service.Controller;

import com.microservices.cart_service.Dto.CartDto;
import com.microservices.cart_service.Service.CartService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("")
public class CartController {
    @Autowired

    private CartService service;

    @PostMapping("/add")
    public CartDto addToCart(@RequestBody CartDto dto) {
        return service.addToCart(dto);
    }

    @GetMapping("/user/{userId}")
    public List<CartDto> getUserCart(@PathVariable Long userId) {
        return service.getCartByUser(userId);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, String>> deleteItem(@PathVariable Long id) {
        return service.removeItem(id);
    }

    @Transactional
    @DeleteMapping("/clear/{userId}")
    public String clearUserCart(@PathVariable Long userId) {
        return service.clearCart(userId);
    }

}
