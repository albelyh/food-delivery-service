package org.example.dto;


import lombok.Data;
import org.example.domain.PaymentMethod;
@Data
public class PaymentRequestDto {

    private PaymentMethod paymentMethod;
//    private Long payId;
}
