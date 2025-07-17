package org.example.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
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
