package org.example.dto;

public record VerificationOtpDtoRequest(Integer otp, String email, Long phone){//для восст. по тел.
}
