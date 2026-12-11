package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.AuthorDto;
import com.example.bceploxo67.model.AuthorModel;
import com.example.bceploxo67.repository.AuthorRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@Tag(name = "Авторы", description = "CRUD операции с авторами")
public class AuthorApiController {

    @Autowired
    private AuthorRepository authorRepository;

    @GetMapping
    @Operation(summary = "Получить всех авторов", description = "Возвращает список всех авторов")
    @ApiResponse(responseCode = "200", description = "Успешно")
    public List<AuthorDto> getAll() {
        return authorRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить автора по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Автор найден"),
            @ApiResponse(responseCode = "404", description = "Автор не найден")
    })
    public ResponseEntity<AuthorDto> getById(
            @Parameter(description = "ID автора", example = "1") @PathVariable Integer id) {
        AuthorModel author = authorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Автор не найден"));
        return ResponseEntity.ok(toDto(author));
    }

    @PostMapping
    @Operation(summary = "Создать автора")
    @ApiResponse(responseCode = "201", description = "Автор создан")
    public ResponseEntity<AuthorDto> create(@Valid @RequestBody AuthorDto dto) {
        AuthorModel author = new AuthorModel();
        author.setFirstName(dto.getFirstName());
        author.setMiddleName(dto.getMiddleName());
        author.setLastName(dto.getLastName());
        author.setBirthDate(dto.getBirthDate());
        author.setDieDate(dto.getDieDate());
        author.setBiography(dto.getBiography());
        author.setImageUrl(dto.getImageUrl());
        AuthorModel saved = authorRepository.save(author);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(saved));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить автора")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Автор обновлён"),
            @ApiResponse(responseCode = "404", description = "Автор не найден")
    })
    public ResponseEntity<AuthorDto> update(
            @PathVariable Integer id,
            @Valid @RequestBody AuthorDto dto) {
        AuthorModel author = authorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Автор не найден"));
        author.setFirstName(dto.getFirstName());
        author.setMiddleName(dto.getMiddleName());
        author.setLastName(dto.getLastName());
        author.setBirthDate(dto.getBirthDate());
        author.setDieDate(dto.getDieDate());
        author.setBiography(dto.getBiography());
        author.setImageUrl(dto.getImageUrl());
        return ResponseEntity.ok(toDto(authorRepository.save(author)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить автора")
    @ApiResponse(responseCode = "204", description = "Автор удалён")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!authorRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Автор не найден");
        }
        authorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private AuthorDto toDto(AuthorModel a) {
        AuthorDto dto = new AuthorDto();
        dto.setId(a.getId());
        dto.setFirstName(a.getFirstName());
        dto.setMiddleName(a.getMiddleName());
        dto.setLastName(a.getLastName());
        dto.setBirthDate(a.getBirthDate());
        dto.setDieDate(a.getDieDate());
        dto.setBiography(a.getBiography());
        dto.setImageUrl(a.getImageUrl());
        return dto;
    }
}