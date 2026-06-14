package com.mcsp.userservice.Services;

import com.mcsp.userservice.Dto.UserDto;
import com.mcsp.userservice.Entity.User;
import com.mcsp.userservice.Repos.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = mapToEntity(userDto);

        User savedUser = userRepo.save(user);

        return mapToDto(savedUser);
    }

    @Override
    public UserDto getUserById(Long id) {
        return userRepo.findById(id).map(this::mapToDto).orElse(null);
    }

    @Override
    public void updateUserById(Long id, UserDto userDto) {
        User user = userRepo.findById(id).orElseThrow(
                () ->  new IllegalArgumentException("no such user exists with this id")
        );
        User SavedUser = mapToEntity(userDto);
        userRepo.save(SavedUser);
    }

    private UserDto mapToDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setSurname(user.getSurname());
        dto.setEmail(user.getEmail());
        dto.setAddress(user.getAddress());
        dto.setAlerting(user.isAlerting());
        dto.setEnergyAlertingThreshold(user.getEnergyAlertingThreshold());
        return dto;
    }

    private User mapToEntity(UserDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setSurname(dto.getSurname());
        user.setEmail(dto.getEmail());
        user.setAddress(dto.getAddress());
        user.setAlerting(dto.isAlerting());
        user.setEnergyAlertingThreshold(dto.getEnergyAlertingThreshold());
        return user;
    }
}