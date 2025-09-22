package org.example.dto;

import lombok.Data;
import org.example.domain.Role;

import java.util.UUID;

@Data
public class UserResponseDto {

    private UUID id;
    private String email;
    private Role role;
}

