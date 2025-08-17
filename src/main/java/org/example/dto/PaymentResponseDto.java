package org.example.dto;

import lombok.Data;
import org.example.domain.PaymentMethod;
@Data
public class PaymentResponseDto {

    private PaymentMethod paymentMethod;
}
