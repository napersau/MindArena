package com.mindarena.mindarena_backend.service;


import com.mindarena.mindarena_backend.dto.request.ForgotPasswordRequest;

public interface PasswordResetService {
    void sendPasswordResetOtp(ForgotPasswordRequest request);
    boolean verifyOtp(ForgotPasswordRequest request);
    void resetPassword(ForgotPasswordRequest request);
}
