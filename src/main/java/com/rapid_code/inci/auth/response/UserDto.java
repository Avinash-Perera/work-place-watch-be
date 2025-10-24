package com.rapid_code.inci.auth.response;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private String id;
    private String fullName;
    private String email;
    private String phone; // optional, may be null if not stored
    private String department;
    private List<String> roles;
}
