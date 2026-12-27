package com.doziem.Library_Management.payload.response;

import com.doziem.Library_Management.payload.request.UserRequest;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {
    private String token;
    private String message;
    private String title;
    private UserRequest user;
}
