package com.rapid_code.inci.user;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class UserListResponse {
    private String id;
    private String fullName;
    private String email;
    private String position;
    private String department;
    private List<String> roles;
}

