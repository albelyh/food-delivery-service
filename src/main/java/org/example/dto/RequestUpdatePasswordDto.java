package org.example.dto;

import lombok.Data;

@Data
public class RequestUpdatePasswordDto {
    private String email;
    private String password;
    private String newPassword;
}
