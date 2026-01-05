package com.Lovable.lovableClone.dto.member;

import com.Lovable.lovableClone.enums.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(
        @NotNull ProjectRole role) {
}
