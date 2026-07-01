package com.gildas.microservices.product_service.services;

import com.gildas.microservices.product_service.dto.ProductRequest;
import com.gildas.microservices.product_service.models.Product;
import com.gildas.microservices.product_service.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class ProductService {
    private ProductRepository productRepository;

    public Product creatProduct(ProductRequest productRequest) {
        Product product=new Product();
        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        return productRepository.save(product);
    }

    public List<Product>getProduct() {
        return productRepository.findAll();
    }

    public Product getProduct(String id) {
        Optional <Product> product= productRepository.findById(id);
        if(product.isPresent())
            return product.get();
        else
            throw new RuntimeException(" Das Product mit dieser Id ist nicht vorhanden ");
    }

    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }

    public Product updateProduct(Product product, String id) {
        Optional <Product> productdb=productRepository.findById(id);
        if (productdb.isPresent()){
            Product product1=productdb.get();
            product1.setName(product.getName());
            product1.setDescription(product.getDescription());
            product1.setPrice(product.getPrice());

            return  productRepository.save(product1);
        }
        else throw new RuntimeException("this Product do not exist");
    }
}
