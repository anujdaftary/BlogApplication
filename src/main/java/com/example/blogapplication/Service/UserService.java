package com.example.blogapplication.Service;

import com.example.blogapplication.Dtos.CreateUserDto;
import com.example.blogapplication.Dtos.LoginUserDto;
import com.example.blogapplication.Dtos.UserResponseDto;
import com.example.blogapplication.Entity.UserEntity;
import com.example.blogapplication.Repository.UserRepository;
import com.example.blogapplication.Security.jwt.JWTService;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public UserService(UserRepository userRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder, JWTService jwtService) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponseDto createUser(CreateUserDto createUserDTO) {
        // TODO: Encrypt password ✅
        // TODO: validate email
        // TODO: check username already exist or not

        var newUserEntity = modelMapper.map(createUserDTO, UserEntity.class);
        newUserEntity.setPassword(passwordEncoder.encode(createUserDTO.getPassword()));
        var savedUser = userRepository.save(newUserEntity);
        var userResponseDTO = modelMapper.map(savedUser, UserResponseDto.class);
        userResponseDTO.setToken(jwtService.createJWT(savedUser.getId()));
        return userResponseDTO;

        // If we did not have ModelMapper then -
//        var newuserEntity = new UserEntity();
//        newuserEntity.setUsername(createUserDto.getUsername());
//        newuserEntity.setEmail(createUserDto.getEmail());
//        newuserEntity.setPassword(createUserDto.getPassword());
//        var savedUser = userRepository.save(newuserEntity);
//        var userResponseDto = new UserResponseDto();
//        userResponseDto.setUsername(savedUser.getUsername());
//        userResponseDto.setEmail(savedUser.getEmail());
//        userResponseDto.setId(savedUser.getId());
//        return userResponseDto;

    }

    public UserResponseDto loginUser(LoginUserDto loginUserDTO){
        var userEntity = userRepository.findByUsername(loginUserDTO.getUsername());
        if (userEntity == null) {
            throw new IllegalArgumentException(loginUserDTO.getUsername());
        }
        // TODO : implement password matching
        var passMatch = passwordEncoder.matches(loginUserDTO.getPassword(), userEntity.getPassword());
        if (!passMatch) {
            throw new IllegalArgumentException("Incorrect Password");
        }
        var userResponseDTO = modelMapper.map(userEntity, UserResponseDto.class);

        return userResponseDTO;
    }
    public static class UserNotFoundException extends IllegalArgumentException{}
}
