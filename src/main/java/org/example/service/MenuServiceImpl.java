package org.example.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.Exception.ExistException;
import org.example.Exception.NotFoundException;
import org.example.domain.Menu;
import org.example.domain.Restaurant;
import org.example.dto.MenuRequestDto;
import org.example.dto.MenuResponseDto;
import org.example.repository.MenuRepository;
import org.example.repository.RestaurantRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor

public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;
    private final ModelMapper modelMapper;
    private final RestaurantRepository restRepository;

    @Override
    @Transactional
    public MenuResponseDto add(MenuRequestDto dto, Long restId) {
        boolean result = menuRepository.existsByNameDishAndRestaurantsId(dto.getNameDish(), restId);
        if (result) {
            throw new ExistException("Already exist");
        }
            Menu menu = convertToMenu(dto);

            //для сопоставления ресторана
            Restaurant restaurant = restRepository.findById(restId).
                    orElseThrow(() -> NotFoundException.entityNotFound("Restaurant", restId));

            menu.getRestaurants().add(restaurant);
            menuRepository.save(menu);
            return convertToDto(menu);

    }

    @Override
    public MenuResponseDto get(Long menuId) {
        Menu menu = menuRepository.findById(menuId).orElseThrow(() -> NotFoundException.entityNotFound("Menu", menuId));
        return convertToDto(menu);
    }

    @Override
    public List<MenuResponseDto> getAllMenuRestaurant(Long restId) {
        List<Menu> byRestaurantId = menuRepository.findByRestaurantsId(restId);
        Restaurant restaurant = restRepository.findById(restId).orElseThrow(() -> new NotFoundException("Not found"));
        return restaurant.getMenuList().stream().map(this::convertToDto).collect(Collectors.toList());

    }


    @Override
    @Transactional
    public MenuResponseDto updatePartially(MenuRequestDto dto, Long menuId) {
        Menu menu = menuRepository.findById(menuId).orElseThrow(() -> NotFoundException.entityNotFound("Menu", menuId));
        modelMapper.map(dto, menu);
        menuRepository.save(menu);
        return convertToDto(menu);
    }

    @Override
    @Transactional
    public MenuResponseDto fullUpdate(MenuRequestDto dto, Long menuId) {
        Menu menu = menuRepository.findById(menuId).orElseThrow(() -> NotFoundException.entityNotFound("Menu", menuId));
        menu.setNameDish(dto.getNameDish());
        menu.setDescription(dto.getDescription());
        menu.setPrice(dto.getPrice());
        menu.setCookingTime(dto.getCookingTime());
        menuRepository.save(menu);
        return convertToDto(menu);
    }

    @Override
    @Transactional
    public void delete(Long menuId) {
        Menu menu = menuRepository.findById(menuId).orElseThrow(() -> NotFoundException.entityNotFound("Menu", menuId));
        menuRepository.delete(menu);
    }

    public MenuResponseDto convertToDto(Menu menu) {
        return modelMapper.map(menu, MenuResponseDto.class);
    }

    public Menu convertToMenu(MenuRequestDto menuDto) {
        return modelMapper.map(menuDto, Menu.class);
    }


}
