package com.microservice.inventory_service.Controller;

import com.microservice.inventory_service.Dto.InventoryDto;
import com.microservice.inventory_service.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService service;

    @PostMapping("/add")
    public InventoryDto addStock(@RequestBody InventoryDto dto) {
        return service.addStock(dto);
    }

    @GetMapping("/product/{productId}")
    public InventoryDto getStock(@PathVariable Long productId) {
        return service.getStockByProductId(productId);
    }

    @PutMapping("/reduce/{productId}/{qty}")
    public void reduceStock(@PathVariable Long productId,
                            @PathVariable int qty) {
        service.reduceStock(productId, qty);
    }
    @PutMapping("/update")
    public InventoryDto updateStock(@RequestBody InventoryDto dto) {
        return service.updateStock(dto);
    }

}

