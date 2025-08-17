package org.example.service;

import org.example.dto.PaymentRequestDto;
import org.example.dto.PaymentResponseDto;

import java.util.List;


public interface PaymentService {
    PaymentResponseDto add(PaymentRequestDto dto,Long restId);

    PaymentResponseDto get(Long id);

    PaymentResponseDto update(PaymentRequestDto dto, Long id);

    void delete(Long id);

    List<PaymentResponseDto> getAllRestaurantPayments(Long restId);
}
