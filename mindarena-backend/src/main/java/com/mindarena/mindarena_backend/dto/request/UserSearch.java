package com.mindarena.mindarena_backend.dto.request;

import lombok.Data;

@Data
public class UserSearch {
    private Long userId;
    private String username;
    private String firstName;
    private String lastName;
    private String fullName;
}
