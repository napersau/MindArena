package com.mindarena.mindarena_backend.utils;


import com.mindarena.mindarena_backend.entity.User;
import com.mindarena.mindarena_backend.exception.AppException;
import com.mindarena.mindarena_backend.exception.ErrorCode;
import com.mindarena.mindarena_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SecurityUtil {

    private final UserRepository userRepository;

    public User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }
}
