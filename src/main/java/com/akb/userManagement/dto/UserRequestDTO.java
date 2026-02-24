package com.akb.userManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UserRequestDTO {

    @NotBlank
    private String name;

    @Email
    private String email;

    @Min(18)
    private Integer age;

    private String phone;
    private String city;
    private String country;
//    private LocalDate dob;
    private Boolean active;

}
