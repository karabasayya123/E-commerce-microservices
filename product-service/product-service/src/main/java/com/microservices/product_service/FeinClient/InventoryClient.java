package com.microservices.product_service.FeinClient;

import com.microservices.product_service.Dto.InventoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @PostMapping("/inventory/add")
    InventoryDto addStock(@RequestBody InventoryDto dto);

    @PutMapping("/inventory/update")
    InventoryDto updateStock(@RequestBody InventoryDto dto);

}



