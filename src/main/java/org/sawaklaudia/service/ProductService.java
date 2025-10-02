package org.sawaklaudia.service;

import lombok.extern.slf4j.Slf4j;
import org.sawaklaudia.dto.ProductDto;
import org.sawaklaudia.entities.Product;
import org.sawaklaudia.entities.ProductCategory;
import org.sawaklaudia.mapper.ProductMapper;
import org.sawaklaudia.repositories.ProductCategoryRepository;
import org.sawaklaudia.repositories.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        Product savedProduct = productRepository.save(productMapper.toProduct(newProduct));
        log.info("Saved new product: {}", newProduct.productName());
        return savedProduct;
    }

    public boolean deleteById(Long id) {
        return findById(id)
                .map(product -> {
                    productRepository.deleteById(id);
                    log.info("Deleted product with id: {}", id);
                    return true;
                })
                .orElse(false);
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Transactional
    public Optional<Product> updateProduct(Long id, ProductDto productToUpdate) {
        Optional<Product> existingProduct = findById(id);
        if (existingProduct.isEmpty()) {
            return Optional.empty();
        }

        Product savedProduct = existingProduct.get();
        ProductCategory productCategory = productCategoryRepository.findCategoryByName(productToUpdate.productCategory());
        savedProduct.setProductName(productToUpdate.productName());
        savedProduct.setProductCategory(productCategory);
        log.info("Updated product with id: {}", id);
        return Optional.of(savedProduct);
    }
}
