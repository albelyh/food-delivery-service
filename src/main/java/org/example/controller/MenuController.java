package org.example.controller;


import lombok.RequiredArgsConstructor;

import org.example.dto.MenuRequestDto;
import org.example.dto.MenuResponseDto;
import org.example.service.MenuService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/menu")
public class MenuController {

    private final MenuService service;


    @PostMapping("/add/{restId}")
    public ResponseEntity<MenuResponseDto> add(@RequestBody MenuRequestDto dto, @PathVariable Long restId) {
        return ResponseEntity.ok(service.add(dto, restId));
    }

    @GetMapping("/get/{menuId}")
    public ResponseEntity<MenuResponseDto> get(@PathVariable Long menuId) {
        return ResponseEntity.ok(service.get(menuId));
    }

    @GetMapping("/getAll/{restId}")
    public ResponseEntity<List<MenuResponseDto>> getAllMenuRestaurant(@PathVariable Long restId) {
        return ResponseEntity.ok(service.getAllMenuRestaurant(restId));
    }

    @PatchMapping("/{menuId}")
    public ResponseEntity<MenuResponseDto> updatePartially(@RequestBody MenuRequestDto dto, @PathVariable Long menuId) {
        return ResponseEntity.ok(service.updatePartially(dto, menuId));
    }

    @PutMapping("/{menuId}")
    public ResponseEntity<MenuResponseDto> fullUpdate(@RequestBody MenuRequestDto dto, @PathVariable Long menuId) {
        return ResponseEntity.ok(service.fullUpdate(dto, menuId));
    }

    @DeleteMapping("/{menuId}")
    public ResponseEntity<Void> delete(@PathVariable Long menuId) {
        service.delete(menuId);
        return ResponseEntity.noContent().build();
    }
}
