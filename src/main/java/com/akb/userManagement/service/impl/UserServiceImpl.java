package com.akb.userManagement.service.impl;

import com.akb.userManagement.dto.UserRequestDTO;
import com.akb.userManagement.dto.UserResponseDTO;
import com.akb.userManagement.entity.User;
import com.akb.userManagement.exception.ResourceNotFoundException;
import com.akb.userManagement.repository.UserRepository;
import com.akb.userManagement.service.UserService;
import com.akb.userManagement.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository repository;

    @Override
    public UserResponseDTO createUser(UserRequestDTO dto) {
        //log.info("Creating user {}", dto.getEmail());
        User user = MapperUtil.toEntity(dto);
        return MapperUtil.toDTO(repository.save(user));
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return repository.findAll()
                .stream()
                .map(MapperUtil::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return MapperUtil.toDTO(user);
    }

    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());

        return MapperUtil.toDTO(repository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
