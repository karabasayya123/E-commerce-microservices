package com.microservice.inventory_service.Service;

import com.microservice.inventory_service.Dto.InventoryDto;

public interface InventoryService {
    InventoryDto addStock(InventoryDto dto);

    InventoryDto getStockByProductId(Long productId);

    void reduceStock(Long productId, int quantity);

    InventoryDto updateStock(InventoryDto dto);
}
