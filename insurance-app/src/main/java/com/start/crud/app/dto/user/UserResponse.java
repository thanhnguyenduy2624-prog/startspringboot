package com.start.crud.app.dto.user;

import com.start.crud.core.domain.user.User;
import com.start.crud.core.domain.user.UserStatus;
import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String username;
    private String fullName;
    private String email;
    private String phone;
    private UserStatus status;

    public static UserResponse from(User user) {
        UserResponse res = new UserResponse();
        res.id = user.getId();
        res.username = user.getUsername();
        res.fullName = user.getFullName();
        res.email = user.getEmail();
        res.phone = user.getPhone();
        res.status = user.getStatus();
        return res;
    }
}
