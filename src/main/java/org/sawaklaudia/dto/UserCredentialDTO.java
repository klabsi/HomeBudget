package org.sawaklaudia.dto;

import lombok.Builder;

@Builder
public record UserCredentialDTO(String username, String password) {
}
