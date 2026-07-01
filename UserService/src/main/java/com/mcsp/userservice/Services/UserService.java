package com.mcsp.userservice.Services;

import com.mcsp.userservice.Dto.UserDto;
import jakarta.validation.Valid;

public interface UserService {
    UserDto createUser(@Valid UserDto userDto);

    UserDto getUserById(Long id);

    void updateUserById(Long id, @Valid UserDto userDto);
}
