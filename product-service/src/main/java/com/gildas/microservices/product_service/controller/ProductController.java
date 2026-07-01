package com.gildas.microservices.product_service.controller;

import com.gildas.microservices.product_service.dto.ProductRequest;
import com.gildas.microservices.product_service.dto.ProductResponse;
import com.gildas.microservices.product_service.models.Product;
import com.gildas.microservices.product_service.services.ProductService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/products")
@AllArgsConstructor
@Slf4j
public class ProductController {
    private ProductService productService;

    @GetMapping
    public ResponseEntity <List<Product>> getProduct(){
        return ResponseEntity.ok(productService.getProduct());
    }

    @GetMapping("/{id}")
    public ResponseEntity <Product> getProduct( @PathVariable String id){
        return ResponseEntity.ok(productService.getProduct(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Product> creatProduct(@RequestBody ProductRequest productRequest) {
        Product product = productService.creatProduct(productRequest);
        log.info("Created product: {}",product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @DeleteMapping("/{id}")
    public  void deleteProduct(@PathVariable String id){
        productService.deleteProduct(id);
        ResponseEntity.noContent();
    }

    @PutMapping("/{id}")
    public ResponseEntity <Product> updateProduct(@PathVariable String id, @RequestBody Product product){
       return ResponseEntity.ok(productService.updateProduct(product,id));
    }
}
