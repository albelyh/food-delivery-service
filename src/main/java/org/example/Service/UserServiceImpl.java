package org.example.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.Exception.IncorrectPasswordException;
import org.example.Exception.InvalidUsernameException;
import org.example.Exception.UserNotFoundException;
import org.example.domain.Role;
import org.example.domain.User;
import org.example.dto.RequestUpdatePasswordDto;
import org.example.dto.RequestrUpdateEmailDto;
import org.example.dto.UserRequestDto;
import org.example.dto.UserResponseDto;
import org.example.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final UserFeignClient feignClient;


    @Override
    @Transactional
    public UserResponseDto addUser(UserRequestDto userRequestDto) {
        userRepository.findByEmail(userRequestDto.getEmail()).ifPresent(t -> {
            throw new InvalidUsernameException("The user with this username already exists");
        });
        User user = convertToUser(userRequestDto);
        user.setRole(Role.USER);//задаем роль для пользователей по умолчанию
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        User saveUser = userRepository.save(user);
        return convertToDto(saveUser);
    }

    @Override
    public UserResponseDto getUser(UUID id) {
        User findUser = userRepository.findById(id).
                orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found"));
        return convertToDto(findUser);
    }

    @Override
    public Page<UserResponseDto> getAllUser(
            Integer page,
            Integer size,
            String sortField) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortField).ascending());
        Page<User> usersPage;
        usersPage = userRepository.findAll(pageable);

        return usersPage.map(this::convertToDto);
    }

    /**
     * обновляем только логин
     */
    @Override
    @Transactional
    public UserResponseDto updateEmail(RequestrUpdateEmailDto dto) {
        User findUser = userRepository.findByEmail(dto.getEmail()).
                orElseThrow(() -> new UserNotFoundException("User with login " + dto.getEmail() + " not found"));
        if (!passwordEncoder.matches(dto.getPassword(), findUser.getPassword())) {
            throw new IncorrectPasswordException("Incorrect user password");
        }
        findUser.setEmail(dto.getNewEmail());
        User saveUser = userRepository.save(findUser);
        return convertToDto(saveUser);
    }

    /**
     * обновляем только пароль
     */
    @Override
    @Transactional
    public UserResponseDto passwordUpdate(RequestUpdatePasswordDto dto) {
        User findUser = userRepository.findByEmail(dto.getEmail()).
                orElseThrow(() -> new UserNotFoundException("User with login " + dto.getEmail() + " not found"));
        if (!passwordEncoder.matches(dto.getPassword(), findUser.getPassword())) {
            throw new IncorrectPasswordException("Incorrect user password");
        }
        findUser.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        User saveUser = userRepository.save(findUser);
        return convertToDto(saveUser);
    }

    @Transactional
    @Override
    public void delete(UUID id) {
        User user = userRepository.findById(id).
                orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found"));
        System.out.println("юзер найден");
        userRepository.delete(user);
        feignClient.delete(id);
    }

    @Override
    @Transactional
    public UserResponseDto changeRole(UUID id, Role role) {
        User findUser = userRepository.findById(id).
                orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found"));
        findUser.setRole(role);
        userRepository.save(findUser);
        return convertToDto(findUser);
    }

    public UserResponseDto convertToDto(User user) {
        return modelMapper.map(user, UserResponseDto.class);
    }

    public User convertToUser(UserRequestDto userRequestDto) {
        return modelMapper.map(userRequestDto, User.class);
    }

}
