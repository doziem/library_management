package com.doziem.Library_Management.mappers;

import com.doziem.Library_Management.domain.Role;
import com.doziem.Library_Management.model.User;
import com.doziem.Library_Management.payload.request.UserRequest;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;

@Component
public class UserMapper {

    public static User toEntity(UserRequest dto) {
        if (dto == null) {
            return null;
        }

        return User.builder()
                .email(dto.getEmail())
                .role(Role.ROLE_USER)
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .googleId(dto.getGoogleId())
                .isVerify(false)
                .active(true)
                .createdAt(ZonedDateTime.now())
                .lastLogin(ZonedDateTime.now())
                .build();
    }
}
