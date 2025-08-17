package org.example.service;

import jakarta.transaction.Transactional;
//import jakarta.validation.constraints.Max;
//import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.example.Exception.ExistException;
import org.example.Exception.NotFoundException;
import org.example.domain.Restaurant;
import org.example.dto.RestRequestDto;
import org.example.dto.RestResponseDto;

import org.example.repository.RestaurantRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class RestServiceImpl implements RestaurantService {

    private final RestaurantRepository restRepository;
    private final ModelMapper modelMapper;


    @Override
    @Transactional
    public RestResponseDto add(RestRequestDto restDto) {

        restRepository.findRestaurantByAddress(
                        restDto.getAddress().getCountry(),
                        restDto.getAddress().getCity(), restDto.getAddress().getStreet(), restDto.getAddress().getBuilding()).
                ifPresent(t -> new ExistException("Already exist"));
        Restaurant restaurant = convertToRestaurant(restDto);
        restRepository.save(restaurant);
        return convertToDto(restaurant);
    }

    @Override
    public RestResponseDto getId(Long restId) {
        Restaurant restaurant = restRepository.findById(restId).
                orElseThrow(() -> NotFoundException.entityNotFound("Restaurant", restId));

        return convertToDto(restaurant);
    }

    @Override
    public Page<RestResponseDto> getAllRest(
            Integer page,
            Integer size,
            String sortField) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortField).ascending());
        Page<Restaurant> restPage;
        restPage = restRepository.findAll(pageable);

        return restPage.map(this::convertToDto);
    }

//    @Override
//    @Transactional
//    public RestResponseDto updatePartially(RestRequestDto restDto, Long restId) {
//        Restaurant restaurant = restRepository.findById(restId).
//                orElseThrow(() ->  NotFoundException.entityNotFound("Restaurant", restId));
//        modelMapper.map(restDto, restaurant);
//        restRepository.save(restaurant);
//        return convertToDto(restaurant);
//    }

    /**
     * мапим вручную, т.к. поля вложенного объекта Address затираются из-за того, что параметр setSkipNullEnabled(true), конфигурации modelMapper,
     * работает только на уровне самого объекта, а не вложенных полей в нем.
     */
    @Override
    @Transactional
    public RestResponseDto updatePartially(RestRequestDto restDto, Long restId) {
        Restaurant restaurant = restRepository.findById(restId).
                orElseThrow(() -> NotFoundException.entityNotFound("Restaurant", restId));
        if (restDto.getRestName() != null) {restaurant.setRestName(restDto.getRestName());}
        if (restDto.getRating() != null) { restaurant.setRating(restDto.getRating());}
        if (restDto.getAddress() != null) {
            if (restDto.getAddress().getCountry() != null) {restaurant.getAddress().setCountry(restDto.getAddress().getCountry());}
            if (restDto.getAddress().getArea() != null) {restaurant.getAddress().setArea(restDto.getAddress().getArea());}
            if (restDto.getAddress().getCity() != null) {restaurant.getAddress().setCity(restDto.getAddress().getCity());}
            if (restDto.getAddress().getStreet() != null) {restaurant.getAddress().setStreet(restDto.getAddress().getStreet());}
            if (restDto.getAddress().getBuilding() != null) {restaurant.getAddress().setBuilding(restDto.getAddress().getBuilding());}
            if (restDto.getAddress().getPhone() != null) {restaurant.getAddress().setPhone(restDto.getAddress().getPhone());}
        }
        restRepository.save(restaurant);
        return convertToDto(restaurant);
    }

    @Override
    @Transactional
    public RestResponseDto fullUpdate(RestRequestDto restDto, Long restId) {
        Restaurant restaurant = restRepository.findById(restId).
                orElseThrow(() -> NotFoundException.entityNotFound("Restaurant", restId));
        restaurant.setRestName(restDto.getRestName());
        restaurant.setRating(restDto.getRating());
        if (restDto.getAddress() != null) {
            restaurant.setAddress(restDto.getAddress());
        }
        restRepository.save(restaurant);
        return convertToDto(restaurant);
    }

    @Override
    @Transactional
    public void delete(Long restId) {
        Restaurant restaurant = restRepository.findById(restId).
                orElseThrow(() -> NotFoundException.entityNotFound("Restaurant", restId));
        restRepository.delete(restaurant);
    }


    public Restaurant convertToRestaurant(RestRequestDto restDto) {
        return modelMapper.map(restDto, Restaurant.class);
    }

    public RestResponseDto convertToDto(Restaurant rest) {
        return modelMapper.map(rest, RestResponseDto.class);
    }
}
