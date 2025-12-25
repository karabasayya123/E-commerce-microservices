package com.microservices.product_service.Service;

import com.microservices.product_service.Dto.productDto;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface productService {
    productDto createProd(productDto dto);

    List<productDto> getAllProd();

    productDto getProductById(Long id);

    productDto updateProd(Long id, productDto dto);

    ResponseEntity<Map<String, String>> deleteProd(Long id);
}
