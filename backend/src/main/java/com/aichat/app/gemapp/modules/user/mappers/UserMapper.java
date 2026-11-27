package com.aichat.app.gemapp.modules.user.mappers;

import java.util.List;

import com.aichat.app.gemapp.modules.user.dto.UserDtos;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.entity.UserIdentity;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDtos.UserResponse toResponse(User user, List<UserIdentity> identities) {
        return UserDtos.from(user, identities);
    }

    public UserDtos.IdentityResponse toResponse(UserIdentity identity) {
        return UserDtos.IdentityResponse.from(identity);
    }
}
