package org.example.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.Exception.NotFoundException;
import org.example.domain.DeliveryZone;
import org.example.domain.Restaurant;
import org.example.dto.DeliveryRequestDto;
import org.example.dto.DeliveryResponseDto;
import org.example.dto.RestResponseDto;
import org.example.repository.DeliveryRepository;
import org.example.repository.RestaurantRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final RestaurantRepository restRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public DeliveryResponseDto add(DeliveryRequestDto dto, Long restId) {
        Restaurant restaurant = restRepository.findById(restId).
                orElseThrow(() -> NotFoundException.entityNotFound("Restaurant", restId));

        DeliveryZone deliveryZone = convertToDeliveryZone(dto);
        deliveryZone.setRestaurant(restaurant);
        deliveryRepository.save(deliveryZone);
        return convertToDeliveryDto(deliveryZone);
    }



    @Override
    public List<DeliveryResponseDto> get(Long restId) {
        Restaurant restaurant = restRepository.findById(restId).
                orElseThrow(() -> NotFoundException.entityNotFound("Restaurant", restId));
        return restaurant.getDelivery().stream().map(this::convertToDeliveryDto).collect(Collectors.toList());

    }

    @Override
    public Page<DeliveryResponseDto> getAllDeliveryByRest(Long restId,
            Integer page,
            Integer size,
            String sortField) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortField).ascending());
        Page<DeliveryZone> delPage;

        delPage = deliveryRepository.findByRestaurant_Id(restId, pageable);

        return delPage.map(this::convertToDeliveryDto);
    }

    @Override
    @Transactional
    public DeliveryResponseDto update(DeliveryRequestDto dto, Long delId) {
        DeliveryZone dz = deliveryRepository.findById(delId).
                orElseThrow(() -> NotFoundException.entityNotFound("DeliveryZone", delId));

        modelMapper.map(dto, dz);
        deliveryRepository.save(dz);
        return convertToDeliveryDto(dz);

    }

    @Override
    @Transactional
    public void delete(Long delId) {
        DeliveryZone dz = deliveryRepository.findById(delId).
                orElseThrow(() -> NotFoundException.entityNotFound("DeliveryZone", delId));
        deliveryRepository.delete(dz);
    }

    public DeliveryZone convertToDeliveryZone(DeliveryRequestDto dto) {
        return modelMapper.map(dto, DeliveryZone.class);
    }

    public DeliveryResponseDto convertToDeliveryDto(DeliveryZone deliveryZone) {
        return modelMapper.map(deliveryZone, DeliveryResponseDto.class);
    }
}
