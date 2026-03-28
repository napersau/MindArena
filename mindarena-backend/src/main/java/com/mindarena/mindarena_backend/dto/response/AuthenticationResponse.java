package com.mindarena.mindarena_backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class AuthenticationResponse {
    private String token;
    private boolean authenticated;

}