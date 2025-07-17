package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.Service.EmailService;
import org.example.domain.ForgotPassword;
import org.example.domain.User;
import org.example.dto.ChangePassword;
import org.example.dto.MailBody;
import org.example.dto.VerificationOtpDtoRequest;
import org.example.repository.ForgotPasswordRepository;
import org.example.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

@RestController
@RequestMapping("/forgotPassword")
@RequiredArgsConstructor
public class ForgotPasswordController {

    private final UserRepository userRepository;
    private final EmailService emailService;
    private final ForgotPasswordRepository forgotPasswordRepository;
    private final PasswordEncoder passwordEncoder;


    @PostMapping("/verifyMail/{email}")
    public ResponseEntity<String> verifyEmail(@PathVariable String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("The user with this email not found"));

        int otp = otpGenerator();
        // Генерирует случайный одноразовый код (OTP) для проверки

        MailBody mailBody = MailBody.builder()
                .to(email) // Устанавливает получателя письма
                .text("This is the OTP for your Forgot Password request: " + otp) // Текст письма с OTP
                .subject("OTP for Forgot Password request") // Тема письма
                .build(); // Собирает объект письма

        ForgotPassword fp = ForgotPassword.builder()
                .otp(otp) // Сохраняет сгенерированный OTP
                .expirationTime(LocalDateTime.now().plusMinutes(5)) // Время истечения OTP — текущий момент + 5 минут
                .user(user) // Ассоциирует эту запись с найденным пользователем
                .build(); // Собирает объект ForgotPassword

        emailService.sendSimpleMessage(mailBody);
        // Отправляет письмо с OTP на email пользователя

        forgotPasswordRepository.save(fp);
        // Сохраняет запись OTP (ForgotPassword) в базе данных

        return ResponseEntity.ok("Email send for verification");
        // Возвращает клиенту успешный ответ
    }

    @PostMapping("/verifyOtp")
    public ResponseEntity<String> verifyOtp(@RequestBody VerificationOtpDtoRequest verOtpDtoRequest) {
        User user = userRepository.findByEmail(verOtpDtoRequest.email())
                .orElseThrow(() -> new UsernameNotFoundException("The user with this email not found"));

        ForgotPassword fp = forgotPasswordRepository.findByOtpAndUser(verOtpDtoRequest.otp(), user)
                // Ищет запись ForgotPassword по этому пользователю и переданному otp
                .orElseThrow(() -> new RuntimeException("Invalid OTP for email: " + verOtpDtoRequest.email()));

        if (fp.getExpirationTime().isBefore(LocalDateTime.now())) {
            user.setForgotPassword(null);
            userRepository.save(user);
            // Проверяет: истекло ли время жизни OTP (если expirationTime раньше текущего момента)
            forgotPasswordRepository.deleteById(fp.getFpid());
            // Если истек, удаляет запись из базы
            return new ResponseEntity<>("OTP has expired!", HttpStatus.EXPECTATION_FAILED);
            // Возвращает ответ с сообщением об истечении OTP и статусом EXPECTATION_FAILED
        }

        return ResponseEntity.ok("Success");
        // Если OTP найден и не истёк — возвращает положительный ответ "Success"
    }

    @PostMapping("/changePassword/{email}")
    public ResponseEntity<String> changePasswordHandler(@RequestBody ChangePassword changePassword, @PathVariable String email) {

        if (!Objects.equals(changePassword.password(), changePassword.repeatPassword())) {
            // Сравнивает введённый пароль и повтор пароля из тела запроса
            // Если они не совпадают —
            return new ResponseEntity<>("Please enter password again!", HttpStatus.EXPECTATION_FAILED);
            // Возвращает сообщение об ошибке и статус EXPECTATION_FAILED
        }

        String encodedPassword = passwordEncoder.encode(changePassword.password());
        // Шифрует (хеширует) новый пароль перед сохранением в базе данных

        userRepository.updatePassword(email, encodedPassword);
        // Вызывает метод репозитория для обновления пароля пользователя с указанным email на зашифрованный пароль

        return ResponseEntity.ok("Password has been changed!");
        // Возвращает успешный ответ "Password has been changed!"
    }

    // переделанные эндпоинты для якобы восстановления пароля по телефону
    //Просто для теста
    @PostMapping("/verification/{phone}")
    public ResponseEntity<String> verificationOtp(@PathVariable Long phone) {
        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("The user with this email not found"));

        int otp = otpGenerator();
        System.out.println("Код для восстановления пароля " + otp);

        ForgotPassword fp = ForgotPassword.builder()
                .otp(otp)
                .expirationTime(LocalDateTime.now().plusMinutes(5))
                .user(user)
                .build();
        forgotPasswordRepository.save(fp);

        return ResponseEntity.ok("The recovery password has been received!");
    }


    @PostMapping("/verifyOtpForRecoveryByPhone")
    public ResponseEntity<String> verifyOtpForRecoveryByPhone(@RequestBody VerificationOtpDtoRequest verOtpDtoRequest) {
        User user = userRepository.findByPhone(verOtpDtoRequest.phone())
                .orElseThrow(() -> new UsernameNotFoundException("The user with this email not found"));

        ForgotPassword fp = forgotPasswordRepository.findByOtpAndUser(verOtpDtoRequest.otp(), user)
                // Ищет запись ForgotPassword по этому пользователю и переданному otp
                .orElseThrow(() -> new RuntimeException("Invalid OTP for email: " + verOtpDtoRequest.email()));

        if (fp.getExpirationTime().isBefore(LocalDateTime.now())) {
            user.setForgotPassword(null);
            userRepository.save(user);
            // Проверяет: истекло ли время жизни OTP (если expirationTime раньше текущего момента)
            forgotPasswordRepository.deleteById(fp.getFpid());
            // Если истек, удаляет запись из базы
            return new ResponseEntity<>("OTP has expired!", HttpStatus.EXPECTATION_FAILED);
            // Возвращает ответ с сообщением об истечении OTP и статусом EXPECTATION_FAILED
        }

        return ResponseEntity.ok("Success");
        // Если OTP найден и не истёк — возвращает положительный ответ "Success"
    }


    @PostMapping("/changePasswordByNumberPhone/{phone}")
    public ResponseEntity<String> changePasswordByNumberPhone(@RequestBody ChangePassword changePassword, @PathVariable Long phone) {
        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new UsernameNotFoundException("The user with this email not found"));
        if (!changePassword.password().equals(changePassword.repeatPassword())) {
            return new ResponseEntity<>("Incorrect enter", HttpStatus.FORBIDDEN);
        }
        String encodedPassword = passwordEncoder.encode(changePassword.password());

        userRepository.updatePasswordByPhone(phone, encodedPassword);
        user.setForgotPassword(null);
        return ResponseEntity.ok("Password has been changed!");

    }


    private Integer otpGenerator() {
        Random random = new Random();
        return random.nextInt(100_000, 999_999);
    }
}
