package org.example.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.Exception.PasswordException;
import org.example.Exception.UserNotFoundException;
import org.example.domain.ForgotPassword;
import org.example.domain.User;
import org.example.dto.ChangePassword;
import org.example.dto.MailBody;
import org.example.dto.VerificationOtpDtoRequest;
import org.example.repository.ForgotPasswordRepository;
import org.example.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class ForgotPasswordServiceImpl implements ForgotPasswordService {

    private final UserRepository userRepository;
    private final EmailService emailService;
    private final ForgotPasswordRepository forgotPasswordRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public String verifyEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("The user with this email not found"));

        int otp = otpGenerator();
        // Генерирует случайный одноразовый код (OTP) для проверки

        MailBody mailBody = MailBody.builder()
                .to(email) // Устанавливает получателя письма
                .text("This is the OTP for your Forgot Password request: " + otp) // Текст письма с OTP
                .subject("OTP for Forgot Password request") // Тема письма
                .build();

        ForgotPassword fp = ForgotPassword.builder()
                .otp(otp) // Сохраняет сгенерированный OTP
                .expirationTime(LocalDateTime.now().plusMinutes(5)) // Время истечения OTP — текущий момент + 5 минут
                .user(user) // Ассоциирует эту запись с найденным пользователем
                .build();

        emailService.sendSimpleMessage(mailBody);
        // Отправляет письмо с OTP на email пользователя

        forgotPasswordRepository.save(fp);
        // Сохраняет запись OTP (ForgotPassword) в базе данных

        return "Email send for verification";
        // Возвращает клиенту успешный ответ
    }

    @Override
    @Transactional
    public String verifyOtp(VerificationOtpDtoRequest verOtpDtoRequest) {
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
            return "OTP has expired!";
            // Возвращает ответ с сообщением об истечении OTP
        }

        return "Success";
    }

    @Override
    @Transactional
    public void changePasswordHandler(ChangePassword changePassword, String email) {
        if (!Objects.equals(changePassword.password(), changePassword.repeatPassword())) {
            // Сравнивает введённый пароль и повтор пароля из тела запроса
            // Если они не совпадают —
            throw new PasswordException("Please enter password again!", HttpStatus.BAD_REQUEST, "Don't match!");
            // Возвращает сообщение об ошибке
        }

        String encodedPassword = passwordEncoder.encode(changePassword.password());
        // Шифрует (хеширует) новый пароль перед сохранением в базе данных

        userRepository.updatePassword(email, encodedPassword);
        // Вызывает метод репозитория для обновления пароля пользователя с указанным email на зашифрованный пароль

    }

    @Override
    @Transactional
    public String verificationOtp(String phone) {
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

        return "The recovery password has been received!";
    }

    @Override
    @Transactional
    public String verifyOtpForRecoveryByPhone(VerificationOtpDtoRequest verOtpDtoRequest) {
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
            return "OTP has expired!";
            // Возвращает ответ с сообщением об истечении OTP и статусом EXPECTATION_FAILED
        }

        return "Success";
        // Если OTP найден и не истёк — возвращает положительный ответ "Success"
    }

    @Override
    @Transactional
    public void changePasswordByNumberPhone(ChangePassword changePassword, String phone) {

        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new UsernameNotFoundException("The user with this email not found"));
        if (!changePassword.password().equals(changePassword.repeatPassword())) {
            throw new PasswordException( "Incorrect enter", HttpStatus.BAD_REQUEST,"INCORRECT ENTER!");
        }
        String encodedPassword = passwordEncoder.encode(changePassword.password());

        userRepository.updatePasswordByPhone(phone, encodedPassword);
        user.setForgotPassword(null);
        userRepository.save(user);
    }

    private Integer otpGenerator() {
        Random random = new Random();
        return random.nextInt(100_000, 999_999);
    }
}
