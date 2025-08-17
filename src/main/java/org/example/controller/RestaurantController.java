package org.example.controller;


import lombok.RequiredArgsConstructor;
import org.example.dto.RestRequestDto;
import org.example.dto.RestResponseDto;
import org.example.service.RestaurantService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/rest")

public class RestaurantController {

    private final RestaurantService restaurantService;

    @PostMapping("/add")
    public ResponseEntity<RestResponseDto> add(@RequestBody RestRequestDto restDto) {
        return ResponseEntity.ok(restaurantService.add(restDto));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<RestResponseDto> getId(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.getId(id));
    }

    @GetMapping("/getAllRest")
    public Page<RestResponseDto> getAllRest(

            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "20") Integer size,
            @RequestParam(value = "sort", defaultValue = "id") String sortField
    ) {
        return restaurantService.getAllRest(page, size, sortField);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<RestResponseDto> updatePartially(@RequestBody RestRequestDto restDto, @PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.updatePartially(restDto, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestResponseDto> fullUpdate(@RequestBody RestRequestDto restDto, @PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.fullUpdate(restDto, id));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        restaurantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
