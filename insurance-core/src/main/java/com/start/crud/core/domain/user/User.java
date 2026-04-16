package com.start.crud.core.domain.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private Long id;
    private String username;
    private String fullName;
    private String email;
    private String phone;
    private String passwordHash;
    private UserStatus status;
}
