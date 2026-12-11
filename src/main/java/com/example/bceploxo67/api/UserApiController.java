package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.UserDto;
import com.example.bceploxo67.model.UserModel;
import com.example.bceploxo67.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Пользователи", description = "CRUD операции с пользователями")
public class UserApiController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    @Operation(summary = "Получить всех пользователей")
    public List<UserDto> getAll() {
        return userRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить пользователя по ID")
    @ApiResponse(responseCode = "200", description = "Найден")
    public ResponseEntity<UserDto> getById(@PathVariable Integer id) {
        UserModel u = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден"));
        return ResponseEntity.ok(toDto(u));
    }

    @PostMapping
    @Operation(summary = "Создать пользователя")
    public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Логин уже занят");
        }
        UserModel u = new UserModel();
        applyDto(u, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(userRepository.save(u)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить пользователя")
    public ResponseEntity<UserDto> update(@PathVariable Integer id, @Valid @RequestBody UserDto dto) {
        UserModel u = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден"));
        applyDto(u, dto);
        return ResponseEntity.ok(toDto(userRepository.save(u)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить пользователя")
    @ApiResponse(responseCode = "204", description = "Удалён")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден");
        }
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyDto(UserModel u, UserDto dto) {
        u.setUsername(dto.getUsername());
        u.setPassword(dto.getPassword());
        u.setFirstName(dto.getFirstName());
        u.setMiddleName(dto.getMiddleName());
        u.setLastName(dto.getLastName());
        u.setIdRole(dto.getIdRole());
        u.setBirthDate(dto.getBirthDate());
        u.setPhone(dto.getPhone());
        u.setStatus(dto.getStatus() != null ? dto.getStatus() : "Активен");
    }

    private UserDto toDto(UserModel u) {
        UserDto dto = new UserDto();
        dto.setId(u.getId());
        dto.setUsername(u.getUsername());
        dto.setPassword(u.getPassword());
        dto.setFirstName(u.getFirstName());
        dto.setMiddleName(u.getMiddleName());
        dto.setLastName(u.getLastName());
        dto.setIdRole(u.getIdRole());
        dto.setBirthDate(u.getBirthDate());
        dto.setPhone(u.getPhone());
        dto.setStatus(u.getStatus());
        return dto;
    }
}