package com.start.crud.app.dto.user;

import com.start.crud.core.domain.user.UserStatus;
import lombok.Data;

@Data
public class UserRequest {

    private String username;
    private String fullName;
    private String email;
    private String phone;
    private String passwordHash;
    private UserStatus status;
}
