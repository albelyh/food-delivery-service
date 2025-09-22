package org.example.controller;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.example.Service.UserService;
import org.example.domain.Role;
import org.example.dto.RequestUpdatePasswordDto;
import org.example.dto.RequestrUpdateEmailDto;
import org.example.dto.UserRequestDto;
import org.example.dto.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/userController")
public class UserController {
    private final UserService userService;

    @PostMapping("/public/add")
    public ResponseEntity<UserResponseDto> addUser(@RequestBody UserRequestDto userRequestDto) {
        return new ResponseEntity(userService.addUser(userRequestDto), HttpStatus.CREATED);
    }

    @PatchMapping("/user/update/email")
    public ResponseEntity<UserResponseDto> updateEmail(@RequestBody RequestrUpdateEmailDto dto) {
        return new ResponseEntity(userService.updateEmail(dto), HttpStatus.ACCEPTED);
    }

    @PatchMapping("/user/update/password")
    public ResponseEntity<UserResponseDto> updatePassword(@RequestBody RequestUpdatePasswordDto dto) {
        return new ResponseEntity(userService.passwordUpdate(dto), HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/admin/id/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/admin/changeRole/id/{id}/role/{role}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDto> changeRole(@PathVariable UUID id, @PathVariable Role role) {
        return ResponseEntity.ok(userService.changeRole(id, role));
    }

    @GetMapping("/admin/getUser/id/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.getUser(id));
    }

    @GetMapping("/admin/getAllUser")
    @PreAuthorize("hasRole('ADMIN')")
    public Page<UserResponseDto> getAllUser(

            @RequestParam(value = "page", defaultValue = "0") @Min(0)Integer page,
            @RequestParam(value = "size", defaultValue = "10") @Min(1) @Max(50)Integer size,
            @RequestParam(value = "sort", defaultValue = "id") String sortField
    ) {
        return userService.getAllUser(page, size, sortField);
    }
}