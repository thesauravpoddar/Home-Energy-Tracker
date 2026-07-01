package com.mcsp.userservice.Controller;

import com.mcsp.userservice.Dto.UserDto;
import com.mcsp.userservice.Services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping("/user")
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserDto userDto) {
        UserDto user = userService.createUser(userDto);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserId(@PathVariable Long id ) {
        UserDto userDto = userService.getUserById(id);
        if(userDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(userDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(
            @PathVariable Long id, @RequestBody @Valid UserDto userDto
    ) {
        try {
            userService.updateUserById(id, userDto);
            return  ResponseEntity.ok("user updated");
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("no such user found", HttpStatus.NOT_FOUND);
        }
    }

}
