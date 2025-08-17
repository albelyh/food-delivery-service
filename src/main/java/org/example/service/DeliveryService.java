package org.example.service;


import org.example.domain.DeliveryZone;
import org.example.dto.DeliveryRequestDto;
import org.example.dto.DeliveryResponseDto;
import org.example.dto.RestResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface DeliveryService {

    DeliveryResponseDto add(DeliveryRequestDto dto, Long restId);

    List<DeliveryResponseDto>  get(Long delId);

    Page<DeliveryResponseDto> getAllDeliveryByRest(Long restId, Integer page, Integer size, String sortField);

    DeliveryResponseDto update(DeliveryRequestDto dto, Long delId);

    void delete(Long delId);
}
