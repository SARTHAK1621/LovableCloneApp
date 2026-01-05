package com.Lovable.lovableClone.dto.member;

import com.Lovable.lovableClone.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(

        Long userId,
        String username,
        String name,
        ProjectRole projectRole,
        Instant invitedAt
) {
}
