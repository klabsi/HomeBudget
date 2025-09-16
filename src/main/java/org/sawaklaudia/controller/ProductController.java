package org.sawaklaudia.controller;

import org.sawaklaudia.dto.ProductDto;
import org.sawaklaudia.entities.Product;
import org.sawaklaudia.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;


    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        var products = productService.getAllProducts();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @PostMapping("/products")
    public ResponseEntity<Product> saveProduct(@RequestBody ProductDto newProduct) {
        Product savedProduct = productService.saveProduct(newProduct);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }
}
