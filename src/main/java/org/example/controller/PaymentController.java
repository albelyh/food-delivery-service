package org.example.controller;


import lombok.RequiredArgsConstructor;
import org.example.dto.PaymentRequestDto;
import org.example.dto.PaymentResponseDto;
import org.example.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payment")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/add/{restId}")
    public ResponseEntity<PaymentResponseDto> add(@RequestBody PaymentRequestDto dto, @PathVariable Long restId) {
        return ResponseEntity.ok(paymentService.add(dto, restId));

    }

    @GetMapping("/get/{payId}")
    public ResponseEntity<PaymentResponseDto> get(@PathVariable Long payId) {
        return ResponseEntity.ok(paymentService.get(payId));
    }

    @PatchMapping("/update/{payId}")
    public ResponseEntity<PaymentResponseDto> update(@RequestBody PaymentRequestDto dto, @PathVariable Long payId) {
        return ResponseEntity.ok(paymentService.update(dto, payId));
    }

    @DeleteMapping("/{payId}")
    public ResponseEntity<Void> delete(@PathVariable Long payId) {
        paymentService.delete(payId);
        return ResponseEntity.noContent().build();
    }

  @GetMapping("/getAllRestaurantPayments/{restId}")
    public ResponseEntity<List<PaymentResponseDto>> getAllRestaurantPayments(@PathVariable Long restId) {
        return ResponseEntity.ok(paymentService.getAllRestaurantPayments(restId));

    }

}
