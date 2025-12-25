package com.microservices.product_service.Controller;

import com.microservices.product_service.Dto.productDto;
import com.microservices.product_service.Service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/products")
public class productController {

    @Autowired
    private productService prodService;

    @PostMapping("/create")
    public productDto createProduct(@RequestBody productDto dto){
        return prodService.createProd(dto);
    }

    @GetMapping("/getAll")
    public List<productDto> getAll(){
        return prodService.getAllProd();
    }

    @GetMapping("/getById/{id}")
    public productDto getProdById(@PathVariable Long id){
        return prodService.getProductById(id);
    }

    @PutMapping("/update/{id}")
    public productDto updateProduct(@PathVariable Long id,@RequestBody productDto dto){
        return prodService.updateProd(id,dto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, String>> deleteProd(@PathVariable Long id) {
        return prodService.deleteProd(id);
    }
}

