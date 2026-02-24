package com.akb.userManagement.util;

import com.akb.userManagement.dto.UserRequestDTO;
import com.akb.userManagement.dto.UserResponseDTO;
import com.akb.userManagement.entity.User;

public class MapperUtil {

    public static User toEntity(UserRequestDTO dto) {
        return User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .age(dto.getAge())
                .city(dto.getCity())
                .active(dto.getActive())
                .build();
    }

    public static UserResponseDTO toDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .age(user.getAge())
                .city(user.getCity())
                .active(user.getActive())
                .build();
    }
}
