package com.mindarena.mindarena_backend.service;



import com.mindarena.mindarena_backend.dto.request.GoogleAccountRequest;
import com.mindarena.mindarena_backend.dto.request.UserCreateRequest;
import com.mindarena.mindarena_backend.dto.request.UserUpdateRequest;
import com.mindarena.mindarena_backend.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserCreateRequest request) ;
    List<UserResponse> getUsers();
    UserResponse updateUser(UserUpdateRequest request);
    UserResponse changePassword(UserUpdateRequest request);
    UserResponse getMyInfo();
    List<UserResponse> searchUsers(String username);
    List<UserResponse> searchUsersByFullName(String fullName);
    UserResponse getUserById(Long userId);
    UserResponse updateActiveUser(Long userId);
    UserResponse createByGoogleAccount(GoogleAccountRequest request);
}
