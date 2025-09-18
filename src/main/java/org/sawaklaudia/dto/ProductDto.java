package org.sawaklaudia.dto;

import lombok.Builder;

@Builder
public record ProductDto(Long id, String productName, String productCategory) {
}
