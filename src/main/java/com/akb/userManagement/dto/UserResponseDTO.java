package com.akb.userManagement.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String city;
    private Boolean active;
}
