package com.example.lab_4.Service;

import com.example.lab_4.DTO.UserRequestDto;
import com.example.lab_4.DTO.UserResponseDto;
import com.example.lab_4.Model.User;
import com.example.lab_4.Repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        userRepository.createTable();
    }
    private UserResponseDto toDto(User user) {
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setId(user.getId());
        userResponseDto.setName(user.getName());
        userResponseDto.setEmail(user.getEmail());
        return userResponseDto;
    }
    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream().map(this::toDto).collect(Collectors.toList());
    }
    public UserResponseDto getUserById(int id) {
        try{
            return toDto(userRepository.findById(id));
        }catch (EmptyResultDataAccessException ex){
            return null;
        }
    }
    public UserResponseDto getUserByName(String login) {
        try{
            return toDto(userRepository.findByName(login));
        }catch (EmptyResultDataAccessException ex){
            return null;
        }
    }
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        User user = new User();
        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(new Argon2PasswordEncoder(32,64,1,15*1024,2).encode(userRequestDto.getPassword()));
        try {
            return toDto(userRepository.create(user));
        }catch (DataIntegrityViolationException ex){
            return null;
        }
    }
    public void updateUser(int id, String newName) {
        if (newName.matches("^[a-zA-Z0-9._-]{1,50}$")){
            userRepository.update(id, newName);
        }
    }
    public void deleteUser(int id) {
        userRepository.delete(id);
    }
}
