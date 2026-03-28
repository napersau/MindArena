package com.mindarena.mindarena_backend.dto.request;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ForgotPasswordRequest {

    @Email(message = "Email không hợp lệ")
    private String email;

    private String otp;

    private String newPassword;
}
