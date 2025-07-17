package org.example.Service;

import org.example.domain.Role;
import org.example.dto.RequestUpdatePasswordDto;
import org.example.dto.RequestrUpdateEmailDto;
import org.example.dto.UserRequestDto;
import org.example.dto.UserResponseDto;
import org.springframework.data.domain.Page;

public interface UserService {
    UserResponseDto addUser(UserRequestDto userRequestDto);

    UserResponseDto getUser(Long id);

    Page<UserResponseDto> getAllUser(Integer page, Integer size, String sortField);

    UserResponseDto updateEmail(RequestrUpdateEmailDto dto);

    UserResponseDto passwordUpdate(RequestUpdatePasswordDto dto);

    void delete(Long id);

    UserResponseDto changeRole(Long id, Role role);
}
