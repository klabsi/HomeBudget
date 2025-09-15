package org.sawaklaudia.response;

import lombok.Builder;

@Builder
public record ProductResponse (String name, String category) {
}
