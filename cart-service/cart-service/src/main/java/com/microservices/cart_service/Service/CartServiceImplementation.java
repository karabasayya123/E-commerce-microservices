package com.microservices.cart_service.Service;

import com.microservices.cart_service.Dto.CartDto;
import com.microservices.cart_service.Entity.CartEntity;
import com.microservices.cart_service.FeignClient.ProductClient;
import com.microservices.cart_service.Dto.ProductDto;
import com.microservices.cart_service.Repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CartServiceImplementation implements CartService {

    @Autowired
    private CartRepository repo;

    @Autowired
    private ProductClient productClient;

    private CartDto convertToDTO(CartEntity entity) {
        CartDto dto = new CartDto();
        dto.setId(entity.getId());
        dto.setProductId(entity.getProductId());
        dto.setQuantity(entity.getQuantity());
        dto.setPrice(entity.getPrice());
        dto.setUserId(entity.getUserId());
        return dto;
    }

    private CartEntity convertToEntity(CartDto dto) {
        CartEntity entity = new CartEntity();
        entity.setProductId(dto.getProductId());
        entity.setQuantity(dto.getQuantity());
        entity.setPrice(dto.getPrice());
        entity.setUserId(dto.getUserId());
        return entity;
    }

    @Override
    public CartDto addToCart(CartDto dto) {
        ProductDto product=productClient.getProduct((dto.getProductId()));
        dto.setPrice(product.getPrice()); // set price from product service

        CartEntity entity = convertToEntity(dto);
        CartEntity saved = repo.save(entity);
        return convertToDTO(saved);
    }


    public List<CartDto> getCartByUser(Long userId) {
        List<CartEntity> entities = repo.findByUserId(userId);
        return entities.stream().map(entity -> {
            CartDto dto = convertToDTO(entity);
            ProductDto product = productClient.getProduct(entity.getProductId());
            dto.setProductName(product.getName());
            dto.setImageUrl(product.getImageUrl());
            dto.setPrice(product.getPrice());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public ResponseEntity<Map<String, String>> removeItem(Long id) {
        repo.deleteById(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Item removed successfully!");
        return ResponseEntity.ok(response);
    }


    @Override
    public String clearCart(Long userId) {
        repo.deleteByUserId(userId);
        return "Cart cleared!";
    }
}
