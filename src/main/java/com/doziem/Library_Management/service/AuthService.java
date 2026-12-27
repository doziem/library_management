package com.doziem.Library_Management.service;

import com.doziem.Library_Management.payload.request.UserRequest;
import com.doziem.Library_Management.payload.response.AuthResponse;

public interface AuthService  {
    AuthResponse signup(UserRequest userRequest);
    AuthResponse login(String email, String password);
    void createPasswordResetToken(String email);
    void resetPassword(String token, String newPassword);
   }
