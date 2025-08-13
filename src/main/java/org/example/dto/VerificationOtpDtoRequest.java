package org.example.dto;

public record VerificationOtpDtoRequest(Integer otp, String email, String phone){//для восст. по тел.
}
