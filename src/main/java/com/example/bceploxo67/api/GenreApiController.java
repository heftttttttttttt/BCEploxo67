package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.GenreDto;
import com.example.bceploxo67.model.GenreModel;
import com.example.bceploxo67.repository.GenreRepository;
import io.swagger.v3.oas.annotations.Operation;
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
@RequestMapping("/api/genres")
@Tag(name = "Жанры", description = "CRUD операции с жанрами")
public class GenreApiController {

    @Autowired
    private GenreRepository genreRepository;

    @GetMapping
    @Operation(summary = "Получить все жанры")
    @ApiResponse(responseCode = "200", description = "Успешно")
    public List<GenreDto> getAll() {
        return genreRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить жанр по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Жанр найден"),
            @ApiResponse(responseCode = "404", description = "Жанр не найден")
    })
    public ResponseEntity<GenreDto> getById(@PathVariable Integer id) {
        GenreModel genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Жанр не найден"));
        return ResponseEntity.ok(toDto(genre));
    }

    @PostMapping
    @Operation(summary = "Создать жанр")
    @ApiResponse(responseCode = "201", description = "Жанр создан")
    public ResponseEntity<GenreDto> create(@Valid @RequestBody GenreDto dto) {
        GenreModel genre = new GenreModel();
        genre.setName(dto.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(genreRepository.save(genre)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить жанр")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Жанр обновлён"),
            @ApiResponse(responseCode = "404", description = "Жанр не найден")
    })
    public ResponseEntity<GenreDto> update(@PathVariable Integer id, @Valid @RequestBody GenreDto dto) {
        GenreModel genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Жанр не найден"));
        genre.setName(dto.getName());
        return ResponseEntity.ok(toDto(genreRepository.save(genre)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить жанр")
    @ApiResponse(responseCode = "204", description = "Жанр удалён")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!genreRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Жанр не найден");
        }
        genreRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private GenreDto toDto(GenreModel g) {
        GenreDto dto = new GenreDto();
        dto.setId(g.getId());
        dto.setName(g.getName());
        return dto;
    }
}