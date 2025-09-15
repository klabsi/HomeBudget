package org.sawaklaudia.service;

import lombok.extern.slf4j.Slf4j;
import org.sawaklaudia.mapper.ProductMapper;
import org.sawaklaudia.repositories.ProductRepository;
import org.sawaklaudia.response.ProductResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public List<ProductResponse> getAllProducts() {
        log.info("Getting all products...");
        return productRepository.findAll().stream()
                .map(productMapper::toProductResponse)
                .collect(Collectors.toList());
    }
}
