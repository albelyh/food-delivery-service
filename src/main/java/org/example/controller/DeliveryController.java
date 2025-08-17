package org.example.controller;


import lombok.RequiredArgsConstructor;

import org.example.dto.DeliveryRequestDto;
import org.example.dto.DeliveryResponseDto;

import org.example.service.DeliveryService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/delivery")
public class DeliveryController {

    private final DeliveryService deliveryService;

    @PostMapping("/add/{restId}")
    public ResponseEntity<DeliveryResponseDto> add(@RequestBody DeliveryRequestDto dto, @PathVariable Long restId) {
        return ResponseEntity.ok(deliveryService.add(dto, restId));
    }

    @GetMapping("/get/{restId}")
    public ResponseEntity<List<DeliveryResponseDto>> get(@PathVariable Long restId) {
        return ResponseEntity.ok(deliveryService.get(restId));
    }

    @GetMapping("/getAllDeliveryByRest/{restId}")

    public Page<DeliveryResponseDto> getAllDeliveryByRest(

            @PathVariable Long restId,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "20") Integer size,
            @RequestParam(value = "sort", defaultValue = "id") String sortField
    ) {
        return deliveryService.getAllDeliveryByRest(restId, page, size, sortField);
    }

    @PatchMapping("/update/{delId}")
    public ResponseEntity<DeliveryResponseDto> update(@RequestBody DeliveryRequestDto dto, @PathVariable Long delId) {
        return ResponseEntity.ok(deliveryService.update(dto, delId));

    }

    @DeleteMapping("/{delId}")
    public ResponseEntity<Void> delete(@PathVariable Long delId) {
        deliveryService.delete(delId);
        return ResponseEntity.noContent().build();
    }
}
