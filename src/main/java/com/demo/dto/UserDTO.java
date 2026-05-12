package com.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class UserDTO {
    @NotBlank
    public String name;
}
