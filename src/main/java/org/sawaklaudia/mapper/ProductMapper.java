package org.sawaklaudia.mapper;

import org.sawaklaudia.entities.Product;
import org.sawaklaudia.dto.ProductDto;
import org.sawaklaudia.entities.ProductCategory;
import org.sawaklaudia.repositories.ProductCategoryRepository;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    private final ProductCategoryRepository productCategoryRepository;

    public ProductMapper(ProductCategoryRepository productCategoryRepository) {
        this.productCategoryRepository = productCategoryRepository;
    }

    public ProductDto toProductDto(Product product) {
        return ProductDto.builder()
                .productName(product.getProductName())
                .productCategory(product.getProductCategory().getCategoryName())
                .build();
    }

    public Product toProduct(ProductDto productDto) {
        return Product.builder()
                .productName(productDto.productName())
                .productCategory(productCategoryRepository.findByCategoryName(productDto.productName()))
                .build();
    }
}
