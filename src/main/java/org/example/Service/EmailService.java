package org.example.Service;

import lombok.RequiredArgsConstructor;
import org.example.dto.MailBody;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender javaMailSender; // основной интерфейс Spring для отправки email. Позволяет отправлять простые и сложные письма.
    // Определяет методы для отправки email.
    public void sendSimpleMessage(MailBody mailBody) {

        SimpleMailMessage message = new SimpleMailMessage();// Создаём новый объект простого письма
        message.setTo(mailBody.to()); // Указываем получателя письма, берем из объекта mailBody
        message.setFrom("belyh2417@gmail.com"); // Указываем адрес отправителя
        message.setSubject(mailBody.subject());  // Указываем тему письма, берем из объекта mailBody
        message.setText(mailBody.text());// Указываем текст письма, берем из объекта mailBody
        javaMailSender.send(message); // Отправляем сформированное письмо через настроенный JavaMailSender
    }
}
