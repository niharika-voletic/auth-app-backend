package com.niharika.auth.services;

import com.niharika.auth.dtos.UserDto;

public interface AuthService {

    UserDto registerUser(UserDto userDto);
}
