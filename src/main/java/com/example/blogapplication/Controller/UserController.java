package com.example.blogapplication.Controller;

import com.example.blogapplication.Dtos.CreateUserDto;
import com.example.blogapplication.Dtos.LoginUserDto;
import com.example.blogapplication.Dtos.UserResponseDto;
import com.example.blogapplication.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService usersService;

    @PostMapping()
    public ResponseEntity<UserResponseDto> createUser(@RequestBody CreateUserDto createUserDTO) {
        var savedUser = usersService.createUser(createUserDTO);
        return ResponseEntity
                .created(URI.create("/users/" + savedUser.getId()))
                .body(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> loginUser(@RequestBody LoginUserDto loginUserDTO) {
        var savedUser = usersService.loginUser(loginUserDTO);
        return ResponseEntity.ok(savedUser);
    }

    @ExceptionHandler(UserService.UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFoundException(UserService.UserNotFoundException e) {
        return ResponseEntity.notFound().build();
    }
    @ExceptionHandler (IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentExcept(IllegalArgumentException e) {
        return ResponseEntity.badRequest().build();
    }
}
