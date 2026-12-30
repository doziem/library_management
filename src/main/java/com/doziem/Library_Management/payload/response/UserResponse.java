package com.doziem.Library_Management.payload.response;

import com.doziem.Library_Management.domain.Role;
import lombok.*;

import java.time.ZonedDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private String fullName;

    private String email;

    private String password;

    private String phone;

    private Role role;

    private String googleId;

    private String profileUrl;

    private ZonedDateTime lastLogin;
}
