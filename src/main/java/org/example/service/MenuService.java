package org.example.service;


import org.example.domain.Menu;
import org.example.dto.MenuRequestDto;
import org.example.dto.MenuResponseDto;

import java.util.List;

public interface MenuService {

    MenuResponseDto add(MenuRequestDto dto, Long restId);

    MenuResponseDto get(Long id);

    List<MenuResponseDto> getAllMenuRestaurant(Long id);

    MenuResponseDto updatePartially(MenuRequestDto dto, Long id);

    MenuResponseDto fullUpdate(MenuRequestDto dto, Long id);

    void delete(Long id);
}
