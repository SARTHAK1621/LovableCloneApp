package com.Lovable.lovableClone.mapper;

import com.Lovable.lovableClone.dto.auth.SignupRequest;
import com.Lovable.lovableClone.dto.auth.UserProfileResponse;
import com.Lovable.lovableClone.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequest signupRequest);

    UserProfileResponse toUserProfileResponse(User user);

}
