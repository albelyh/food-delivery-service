package org.example.Service;

import org.example.dto.ChangePassword;
import org.example.dto.VerificationOtpDtoRequest;


public interface ForgotPasswordService {

    String verifyEmail(String email);

    String verifyOtp(VerificationOtpDtoRequest verOtpDtoRequest);

    void changePasswordHandler(ChangePassword changePassword, String email);

    String verificationOtp(String phone);

    String verifyOtpForRecoveryByPhone(VerificationOtpDtoRequest verOtpDtoRequest);

    void changePasswordByNumberPhone(ChangePassword changePassword, String phone);


}
