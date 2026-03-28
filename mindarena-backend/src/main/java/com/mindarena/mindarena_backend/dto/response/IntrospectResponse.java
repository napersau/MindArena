package com.mindarena.mindarena_backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class IntrospectResponse {
    private boolean valid;
    private Long userId;
}
