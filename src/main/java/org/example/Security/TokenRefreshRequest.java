package org.example.Security;

import lombok.Data;

@Data
public class TokenRefreshRequest {
    private String refreshToken;
}
