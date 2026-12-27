package com.doziem.Library_Management.model;

import com.doziem.Library_Management.domain.AuthProvider;
import com.doziem.Library_Management.domain.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.time.ZonedDateTime;

import static jakarta.persistence.EnumType.STRING;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String userId;

    @Column(nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    @Email(message = "Provide a valid email")
    private String email;

    @Column(nullable = false)
    private String password;

    private String phone;

    @Enumerated(STRING)
    @Column(nullable = false)
    private Role role;

    private AuthProvider authProvider=AuthProvider.LOCAL;

    private String googleId;

    private String profileUrl;

    private boolean isVerify;

    @Builder.Default
    private Boolean active = true;

    @CreationTimestamp
    private ZonedDateTime createdAt;

    @UpdateTimestamp
    private ZonedDateTime updatedAt;

    private ZonedDateTime lastLogin;
}
