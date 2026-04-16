package com.niharika.auth.services;

import com.niharika.auth.dtos.UserDto;
import com.niharika.auth.entities.User;

public interface UserService {

    UserDto createUser(UserDto userDto);
UserDto getUserByEmail(String email);
UserDto updateUser(UserDto userDto, String userId);

void deleteUser(String userID);

UserDto getUserById(String userId);
Iterable<UserDto> getAllUsers();


}
