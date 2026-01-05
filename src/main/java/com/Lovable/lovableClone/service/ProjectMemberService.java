package com.Lovable.lovableClone.service;

import com.Lovable.lovableClone.dto.member.InviteMemberRequest;
import com.Lovable.lovableClone.dto.member.MemberResponse;
import com.Lovable.lovableClone.dto.member.UpdateMemberRoleRequest;
import com.Lovable.lovableClone.dto.project.ProjectRequest;
import com.Lovable.lovableClone.dto.project.ProjectResponse;
import com.Lovable.lovableClone.entity.ProjectMember;

import java.util.List;

public interface ProjectMemberService {


    List<MemberResponse> getProjectMembers(Long projectId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request);

    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request);

    void removeProjectMember(Long projectId, Long memberId);
}
