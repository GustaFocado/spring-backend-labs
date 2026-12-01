package io.github.product.api.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.github.product.api.model.entities.Product;

@RestController 
@RequestMapping("/products")
public class ProductController {
    
    @PostMapping
    public void saveProduct(@RequestBody Product product) {
        System.out.println("Product saved successfully: " + product.productToString());
    }

}
