package com.doziem.Library_Management.payload.request;

import com.doziem.Library_Management.domain.Role;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.ZonedDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {

    private String userId;

    private String fullName;

    private String email;

    private String password;

    private String phone;

    private Role role;

    private boolean isVerify;
    private Boolean active;

    private String googleId;

    private String profileUrl;

    private ZonedDateTime createdAt;

    private ZonedDateTime updatedAt;

    private ZonedDateTime lastLogin;
}
