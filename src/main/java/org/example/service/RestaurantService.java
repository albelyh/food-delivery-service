package org.example.service;

import org.example.domain.Restaurant;
import org.example.dto.RestRequestDto;
import org.example.dto.RestResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;


public interface RestaurantService {

    RestResponseDto add(RestRequestDto restDto);

    RestResponseDto getId(Long id);

    RestResponseDto updatePartially(RestRequestDto restDto, Long id);
    RestResponseDto fullUpdate(RestRequestDto restDto, Long id);

    void delete(Long id);

    Page<RestResponseDto> getAllRest(Integer page, Integer size, String sortField);
}
