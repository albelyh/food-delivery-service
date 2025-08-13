package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.Service.ForgotPasswordService;
import org.example.dto.ChangePassword;
import org.example.dto.VerificationOtpDtoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/forgotPassword")
@RequiredArgsConstructor
public class ForgotPasswordController {
    private final ForgotPasswordService forgotPasswordService;


    @GetMapping("/verifyMail/{email}")
    public ResponseEntity<String> verifyEmail(@PathVariable String email) {
        return ResponseEntity.ok(forgotPasswordService.verifyEmail(email));
    }

    @PostMapping("/verifyOtp")
    public ResponseEntity<String> verifyOtp(@RequestBody VerificationOtpDtoRequest verOtpDtoRequest) {
        return ResponseEntity.ok(forgotPasswordService.verifyOtp(verOtpDtoRequest));
    }

    @PutMapping("/changePassword/{email}")
    public ResponseEntity<Void> changePasswordHandler(@RequestBody ChangePassword changePassword, @PathVariable String email) {
        forgotPasswordService.changePasswordHandler(changePassword, email);
        return ResponseEntity.noContent().build();
    }

    // переделанные эндпоинты для якобы восстановления пароля по телефону
    //Просто для теста
    @GetMapping("/verification/{phone}")
    public ResponseEntity<String> verificationOtp(@PathVariable String phone) {
        return ResponseEntity.ok(forgotPasswordService.verificationOtp(phone));
    }


    @PostMapping("/verifyOtpForRecoveryByPhone")
    public ResponseEntity<String> verifyOtpForRecoveryByPhone(@RequestBody VerificationOtpDtoRequest verOtpDtoRequest) {
        return ResponseEntity.ok(forgotPasswordService.verifyOtpForRecoveryByPhone(verOtpDtoRequest));
    }

    @PutMapping("/changePasswordByNumberPhone/{phone}")
    public ResponseEntity<Void> changePasswordByNumberPhone(@RequestBody ChangePassword changePassword, @PathVariable String phone) {
        forgotPasswordService.changePasswordByNumberPhone(changePassword, phone);
        return ResponseEntity.noContent().build();


    }

}
