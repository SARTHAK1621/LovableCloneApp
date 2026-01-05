package com.Lovable.lovableClone.service;


import com.Lovable.lovableClone.dto.auth.AuthResponse;
import com.Lovable.lovableClone.dto.auth.LoginRequest;

import com.Lovable.lovableClone.dto.auth.SignupRequest;

public interface AuthService {

    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
