package org.sawaklaudia.mapper;

import org.sawaklaudia.entities.Product;
import org.sawaklaudia.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .name(product.getProductName())
                .category(product.getProductCategory().getCategoryName())
                .build();
    }
}
