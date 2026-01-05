package com.Lovable.lovableClone.service;


import com.Lovable.lovableClone.dto.auth.UserProfileResponse;

public interface UserService {

    UserProfileResponse getProfile(Long userId);
}
