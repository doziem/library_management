package com.doziem.Library_Management.service.impl;

import com.doziem.Library_Management.domain.Role;
import com.doziem.Library_Management.exception.CustomException;
import com.doziem.Library_Management.mappers.UserMapper;
import com.doziem.Library_Management.model.User;
import com.doziem.Library_Management.payload.request.UserRequest;
import com.doziem.Library_Management.payload.response.AuthResponse;
import com.doziem.Library_Management.repository.UserRepository;
import com.doziem.Library_Management.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserServiceImplementation customUser;

    @Override
    public AuthResponse signup(UserRequest userRequest) {

        Optional<User> user = userRepository.findByEmail(userRequest.getEmail());

        if (user.isPresent()) {
            throw new CustomException("User with email " + userRequest.getEmail() + " already exists");
        }

        validateUser(userRequest);
        User convertedUser = UserMapper.toEntity(userRequest);
        convertedUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        User saveUser = userRepository.save(convertedUser);

        Authentication authentication = new UsernamePasswordAuthenticationToken(saveUser.getEmail(), saveUser.getPassword());

        SecurityContextHolder.getContext().setAuthentication(authentication);



        return null;
    }

    @Override
    public AuthResponse login(String email, String password) {
        return null;
    }

    @Override
    public void createPasswordResetToken(String email) {

    }

    @Override
    public void resetPassword(String token, String newPassword) {

    }


    private void validateUser(UserRequest dto) {
        if (dto.getEmail() == null || dto.getEmail().isEmpty()) {
            throw new CustomException("Email cannot be empty");
        }
        if (!dto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new CustomException("Provide a valid email");
        }

        if (dto.getPassword() == null || dto.getPassword().isEmpty()) {
            throw new CustomException("Password cannot be empty");
        }

        if (dto.getRole().equals(Role.ROLE_ADMIN)) {
            throw new CustomException("Cannot assign admin role");
        }

        if (dto.getPassword().length() < 8 || !dto.getPassword().matches(".*[A-Z].*") || !dto.getPassword().matches(".*[a-z].*") || !dto.getPassword().matches(".*\\d.*")) {
            throw new CustomException("Password must be at least 8 characters and contain uppercase, lowercase letters, and numbers");
        }
    }
}
