package org.example.dto;

import lombok.Data;
import org.example.domain.Role;

@Data
public class UserResponseDto {

    private Long id;
    private String name;
    private String email;
    private Role role;
}

