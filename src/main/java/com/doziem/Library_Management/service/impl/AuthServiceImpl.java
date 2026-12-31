package com.doziem.Library_Management.service.impl;

import com.doziem.Library_Management.config.JwtProvider;
import com.doziem.Library_Management.domain.Role;
import com.doziem.Library_Management.exception.CustomException;
import com.doziem.Library_Management.exception.ResourceNotFoundException;
import com.doziem.Library_Management.exception.UserException;
import com.doziem.Library_Management.mappers.UserMapper;
import com.doziem.Library_Management.model.User;
import com.doziem.Library_Management.payload.request.UserRequest;
import com.doziem.Library_Management.payload.response.AuthResponse;
import com.doziem.Library_Management.repository.UserRepository;
import com.doziem.Library_Management.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserServiceImplementation customUser;
    private final JwtProvider jwtProvider;

    @Override
    public AuthResponse signup(UserRequest userRequest) {

        Optional<User> user = userRepository.findByEmail(userRequest.getEmail());

        if (user.isPresent()) {
            throw new CustomException("User with email " + userRequest.getEmail() + " already exists");
        }

        validateUser(userRequest);
        userRequest.setRole(Role.ROLE_USER);
        User convertedUser = UserMapper.toEntity(userRequest);
        convertedUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        convertedUser.setLastLogin(ZonedDateTime.now());

        User saveUser = userRepository.save(convertedUser);

        Authentication authentication = new UsernamePasswordAuthenticationToken(convertedUser.getEmail(), saveUser.getPassword());

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtProvider.generateToken(authentication);

        return AuthResponse.builder()
                .token(token)
                .title("Welcome " + saveUser.getFullName())
                .message("User successfully created")
                .user(UserMapper.toResponse(saveUser))
                .build();
    }

    @Override
    public AuthResponse login(String email, String password) {

        User user = userRepository.findByEmail(email).orElseThrow(
                ()-> new ResourceNotFoundException("User not found"));

        if (Boolean.FALSE.equals(user.getActive())) {
            throw new UserException("This account is deactivated");
        }
        Authentication authentication = authenticate(email,password);

        String token = jwtProvider.generateToken(authentication);

        user.setLastLogin(ZonedDateTime.now());

        userRepository.save(user);

        return AuthResponse.builder()
                .token(token)
                .title("Welcome " + user.getFullName())
                .message("Login successfully")
                .user(UserMapper.toResponse(user))
                .build();
    }

    private Authentication authenticate(String email, String password) {
        UserDetails userDetails = customUser.loadUserByUsername(email);

        if(!passwordEncoder.matches(password, userDetails.getPassword())){
            throw new CustomException("");
        }
        return new UsernamePasswordAuthenticationToken(email, null, userDetails.getAuthorities());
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
