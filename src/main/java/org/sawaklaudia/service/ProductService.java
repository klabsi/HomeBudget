package org.sawaklaudia.service;

import lombok.extern.slf4j.Slf4j;
import org.sawaklaudia.entities.Product;
import org.sawaklaudia.entities.ProductCategory;
import org.sawaklaudia.mapper.ProductMapper;
import org.sawaklaudia.repositories.ProductCategoryRepository;
import org.sawaklaudia.repositories.ProductRepository;
import org.sawaklaudia.dto.ProductDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductService {
    private final ProductCategoryRepository productCategoryRepository;

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper,
                          ProductCategoryRepository productCategoryRepository) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.productCategoryRepository = productCategoryRepository;
    }

    public List<ProductDto> getAllProducts() {
        log.info("Getting all products...");
        return productRepository.findAll().stream()
                .map(productMapper::toProductDto)
                .collect(Collectors.toList());
    }

    public Product saveProduct(ProductDto newProduct) {
        log.info("Saving new product: {}", newProduct.productName());
        return productRepository.save(productMapper.toProduct(newProduct));
    }

    public void deleteById(Long id) {
        log.info("Deleting product with id: {}", id);
        productRepository.deleteById(id);
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public void updateProduct(Long id, ProductDto productToUpdate) {
        log.info("Updating product with id: {}", id);
        Optional<Product> existingProduct = findById(id);
        if(existingProduct.isPresent()) {
            Product savedProduct = existingProduct.get();
            savedProduct.setProductName(productToUpdate.productName());
            ProductCategory productCategory = productCategoryRepository.findCategoryByName(productToUpdate.productCategory());
            savedProduct.setProductCategory(productCategory);
            productRepository.save(savedProduct);
        }
    }
}
