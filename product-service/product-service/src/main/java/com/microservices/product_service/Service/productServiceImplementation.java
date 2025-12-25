package com.microservices.product_service.Service;

import com.microservices.product_service.Dto.InventoryDto;
import com.microservices.product_service.Dto.productDto;
import com.microservices.product_service.Entity.productEntity;
import com.microservices.product_service.FeinClient.InventoryClient;
import com.microservices.product_service.Repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class productServiceImplementation implements productService {

    @Autowired
    private productRepository prodReop;

    @Autowired
    private InventoryClient inventoryClient; // Feign client to Inventory Service


    private productDto convertToDTO(productEntity entity) {
        productDto dto = new productDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setPrice(entity.getPrice());
        dto.setQuantity(entity.getQuantity());
        dto.setCategory(entity.getCategory());
        dto.setImageUrl(entity.getImageUrl());
        return dto;
    }

    private productEntity convertToEntity(productDto dto) {
        productEntity entity = new productEntity();
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        entity.setQuantity(dto.getQuantity());
        entity.setCategory(dto.getCategory());
        entity.setImageUrl(dto.getImageUrl());
        return entity;
    }

    @Override
    public productDto createProd(productDto dto) {
        //Save product in Product DB
        productEntity entity = convertToEntity(dto);
        productEntity saved = prodReop.save(entity);

        //Send productId and quantity to Inventory Service
        InventoryDto inventoryDto = new InventoryDto();
        inventoryDto.setProductId(saved.getId());
        inventoryDto.setQuantity(dto.getQuantity()); // quantity from product DTO
        inventoryClient.addStock(inventoryDto);       // call to Inventory Service

        //Return saved product DTO
        return convertToDTO(saved);
    }


    @Override
    public List<productDto> getAllProd(){
        return prodReop.findAll()
                .stream()
                .map(this :: convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public productDto getProductById(Long id) {
        productEntity entity = prodReop.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return convertToDTO(entity);
    }

    @Override
    public productDto updateProd(Long id, productDto dto) {

        productEntity entity = prodReop.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Update product details
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        entity.setCategory(dto.getCategory());
        entity.setImageUrl(dto.getImageUrl());
        entity.setQuantity(dto.getQuantity());

        productEntity updated = prodReop.save(entity);

        // Inventory DTO
        InventoryDto inventoryDto = new InventoryDto();
        inventoryDto.setProductId(id);
        inventoryDto.setQuantity(dto.getQuantity());

        try {
            // Try update
            inventoryClient.updateStock(inventoryDto);
        } catch (Exception e) {
            // If inventory not found → create it
            inventoryClient.addStock(inventoryDto);
        }

        return convertToDTO(updated);
    }



    @Override
    public ResponseEntity<Map<String, String>> deleteProd(Long id) {
        prodReop.deleteById(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Product deleted successfully!");

        return ResponseEntity.ok(response);
    }


}
