package org.example.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class ForgotPassword {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer fpid;

    @Column(nullable = false)
    private Integer otp;

    @Column(nullable = false)
    private LocalDateTime expirationTime;

    @OneToOne
    private User user;

    @Override
    public String toString() {
        return "ForgotPassword{" +
                "fpid=" + fpid +
                ", otp=" + otp +
                ", expirationTime=" + expirationTime +
                '}';
    }
}
