package com.microservice.inventory_service.Service;

import com.microservice.inventory_service.Dto.InventoryDto;
import com.microservice.inventory_service.Entity.InventoryEntity;
import com.microservice.inventory_service.Repository.InventoryRepository;
import com.microservice.inventory_service.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryRepository repo;

    @Override
    public InventoryDto addStock(InventoryDto dto) {
        InventoryEntity entity = new InventoryEntity();
        entity.setProductId(dto.getProductId());
        entity.setQuantity(dto.getQuantity());

        InventoryEntity saved = repo.save(entity);
        dto.setId(saved.getId());
        return dto;
    }

    @Override
    public InventoryDto getStockByProductId(Long productId) {
        System.out.println("Checking stock for productId: " + productId);
        InventoryEntity entity = repo.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Product not in inventory"));

        InventoryDto dto = new InventoryDto();
        dto.setId(entity.getId());
        dto.setProductId(entity.getProductId());
        dto.setQuantity(entity.getQuantity());
        return dto;
    }

    @Override
    public void reduceStock(Long productId, int quantity) {
        System.out.println("Reducing stock for productId=" + productId + ", qty=" + quantity);

        InventoryEntity entity = repo.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        if (entity.getQuantity() < quantity) {
            throw new RuntimeException("Out of stock");
        }

        entity.setQuantity(entity.getQuantity() - quantity);
        repo.save(entity);
    }


    @Override
    public InventoryDto updateStock(InventoryDto dto) {
        InventoryEntity stock = repo.findByProductId(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not in inventory"));

        stock.setQuantity(dto.getQuantity());
        InventoryEntity saved = repo.save(stock);

        InventoryDto response = new InventoryDto();
        response.setId(saved.getId());
        response.setProductId(saved.getProductId());
        response.setQuantity(saved.getQuantity());

        return response;
    }


}

