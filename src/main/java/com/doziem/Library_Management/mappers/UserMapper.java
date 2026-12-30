package com.doziem.Library_Management.mappers;

import com.doziem.Library_Management.domain.Role;
import com.doziem.Library_Management.model.User;
import com.doziem.Library_Management.payload.request.UserRequest;
import com.doziem.Library_Management.payload.response.UserResponse;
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
                .role(dto.getRole())
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .googleId(dto.getGoogleId())
                .isVerify(false)
                .active(true)
                .createdAt(ZonedDateTime.now())
                .build();
    }

    public static UserRequest toResponse(User user){
        if (user==null){
            return null;
        }

      return UserRequest.builder()
              .email(user.getEmail())
              .role(user.getRole())
              .fullName(user.getFullName())
              .phone(user.getPhone())
              .googleId(user.getGoogleId())
              .profileUrl(user.getProfileUrl())
              .userId(user.getUserId())
              .isVerify(false)
              .active(true)
              .createdAt(ZonedDateTime.now())
              .lastLogin(ZonedDateTime.now())
              .build();
    }
}
