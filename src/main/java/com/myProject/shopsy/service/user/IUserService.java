package com.myProject.shopsy.service.user;

import com.myProject.shopsy.dto.UserDto;
import com.myProject.shopsy.model.User;
import com.myProject.shopsy.request.CreateUserRequest;
import com.myProject.shopsy.request.UpdateUserRequest;

public interface IUserService {
    User getUserById(Long id);
    User createUser(CreateUserRequest request);
    User updateUser(UpdateUserRequest request, Long id);
    void deleteUser(Long id);

    UserDto convertToDto(User user);

    User getAuthenticatedUser();
}
