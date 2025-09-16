package org.sawaklaudia.dto;

import lombok.Builder;

@Builder
public record ProductDto(String productName, String productCategory) {
}
