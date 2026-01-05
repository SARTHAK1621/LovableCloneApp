package com.Lovable.lovableClone.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user) {
}
