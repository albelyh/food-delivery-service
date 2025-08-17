package org.example.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.Exception.ExistException;
import org.example.Exception.NotFoundException;
import org.example.domain.Payment;
import org.example.domain.Restaurant;
import org.example.dto.PaymentRequestDto;
import org.example.dto.PaymentResponseDto;
import org.example.repository.PaymentRepository;
import org.example.repository.RestaurantRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final RestaurantRepository restRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public PaymentResponseDto add(PaymentRequestDto dto, Long restId) {
        Restaurant restaurant = restRepository.findById(restId).
                orElseThrow(() -> NotFoundException.entityNotFound("Restaurant", restId));

        boolean exist = restaurant.getPayments().stream().
                anyMatch(t -> t.getPaymentMethod().equals(dto.getPaymentMethod()));

        if (exist) {
            throw new ExistException("Already exist");

        }
        Payment payment = convertToPayment(dto);
        restaurant.getPayments().add(payment);
        paymentRepository.save(payment);
        return convertToPaymentDto(payment);
    }

    @Override
    public PaymentResponseDto get(Long payId) {
        Payment payment = paymentRepository.
                findById(payId).orElseThrow(() -> NotFoundException.entityNotFound("Payment", payId));
        return convertToPaymentDto(payment);
    }

    @Override
    @Transactional
    public PaymentResponseDto update(PaymentRequestDto dto, Long payId) {
        Payment payment = paymentRepository.findById(payId).
                orElseThrow(() -> NotFoundException.entityNotFound("Payment", payId));
        modelMapper.map(dto, payment);
        paymentRepository.save(payment);
        return convertToPaymentDto(payment);

    }

    @Override
    @Transactional
    public void delete(Long payId) {
        Payment payment = paymentRepository.findById(payId).
                orElseThrow(() -> NotFoundException.entityNotFound("Payment", payId));
        paymentRepository.delete(payment);
    }

    @Override
    public List<PaymentResponseDto> getAllRestaurantPayments(Long restId) {
        Restaurant restaurant = restRepository.findById(restId).
                orElseThrow(() -> NotFoundException.entityNotFound("Payment", restId));
        return restaurant.getPayments().stream().map(this::convertToPaymentDto).collect(Collectors.toList());
    }

    public Payment convertToPayment(PaymentRequestDto dto) {
        return modelMapper.map(dto, Payment.class);
    }

    public PaymentResponseDto convertToPaymentDto(Payment payment) {
        return modelMapper.map(payment, PaymentResponseDto.class);
    }
}
