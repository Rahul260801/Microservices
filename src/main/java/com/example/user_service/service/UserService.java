package com.example.user_service.service;

import com.example.user_service.dto.UserRequestDto;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.entity.User;
import com.example.user_service.exception.DuplicateEmail;
import com.example.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    @Transactional
    public UserResponse createUser(UserRequestDto dto){
        String email = normalizeEmail(dto.email());
        if (userRepository.existsByEmail(email)){
            throw new DuplicateEmail("User already exists by Email");
        }
        User user = new User();
        user.setName(dto.name().trim());
        user.setEmail(email);
        user.setPhone(dto.phone());

        User saveUser = userRepository.save(user);
        return mapToResponse(saveUser);
    }


    public List<UserResponse> getAll(){
        return userRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    public UserResponse getById(Long id){
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User Id not found"));
        return mapToResponse(user);
    }

    @Transactional
    public UserResponse updateUser(Long id,UserRequestDto dto){
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User Id not found"));
        String email = normalizeEmail(dto.email());
        if (userRepository.existsByEmailAndIdNot(email,id)){
            throw new DuplicateEmail("Email already used by another user");
        }
        user.setName(dto.name().trim());
        user.setEmail(email);
        user.setPhone(dto.phone());

        User updatedUser = userRepository.save(user);
        return mapToResponse(updatedUser);
    }

    public void deleteUser(Long id){
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User Id not found"));
        userRepository.delete(user);
    }

    private String normalizeEmail(String email){
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private UserResponse mapToResponse(User user){
        return new UserResponse(
                user.getId(),user.getName(), user.getEmail(), user.getPhone()
        );
    }
}
