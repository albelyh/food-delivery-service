package org.example.controller;

import org.example.Security.JwtService;
import org.example.Security.TokenRefreshRequest;
import org.example.Security.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        UserDetails user = userDetailsService.loadUserByUsername(request.email());

        final String accessToken = jwtService.generateToken(user);
        final String refreshToken = jwtService.generateRefreshToken(user);

        return ResponseEntity.ok(new AuthenticationResponse(accessToken, refreshToken));
    }


    @PostMapping("/refresh")
    public ResponseEntity<AuthenticationResponse> refresh(@RequestBody TokenRefreshRequest request) {
        String refreshToken = request.getRefreshToken();

        String username = jwtService.extractUsername(refreshToken);
        UserDetails user = userDetailsService.loadUserByUsername(username);

        if (jwtService.isTokenValid(refreshToken, user)) {
            String newAccessToken = jwtService.generateToken(user);
            return ResponseEntity.ok(
                    new AuthenticationResponse(newAccessToken, refreshToken));
        } else {
            throw new RuntimeException("Invalid refresh token");
        }
    }

}

record AuthenticationRequest(String email, String password) {}
record AuthenticationResponse(String accessToken, String refreshToken) {}
/**
 * REST-контроллер, который по POST-запросу (`/api/auth/authenticate`) принимает логин и пароль,
 * находит пользователя, генерирует для него JWT-токен и возвращает этот токен в ответе.
 */