package com.start.crud.infra.persistence.user;

import com.start.crud.core.domain.user.User;
import com.start.crud.core.domain.user.UserStatus;
import org.springframework.stereotype.Component;

@Component
public class UserEntityMapper {

    public UserEntity toEntity(User user) {
        if (user == null) return null;
        return UserEntity.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .passwordHash(user.getPasswordHash())
                .status(user.getStatus() != null ? user.getStatus().name() : null)
                .build();
    }

    public User toDomain(UserEntity entity) {
        if (entity == null) return null;
        return User.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .passwordHash(entity.getPasswordHash())
                .status(entity.getStatus() != null ? UserStatus.valueOf(entity.getStatus()) : null)
                .build();
    }
}
