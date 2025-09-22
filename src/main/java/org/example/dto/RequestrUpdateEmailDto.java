package org.example.dto;

import lombok.Data;

@Data
public class RequestrUpdateEmailDto {
    private String email;
    private String newEmail;
    private String password;
}
