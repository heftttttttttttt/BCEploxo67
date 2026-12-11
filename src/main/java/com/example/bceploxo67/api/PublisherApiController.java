package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.PublisherDto;
import com.example.bceploxo67.model.PublisherModel;
import com.example.bceploxo67.repository.PublisherRepository;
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
@RequestMapping("/api/publishers")
@Tag(name = "Издательства", description = "CRUD операции с издательствами")
public class PublisherApiController {

    @Autowired
    private PublisherRepository publisherRepository;

    @GetMapping
    @Operation(summary = "Получить все издательства")
    public List<PublisherDto> getAll() {
        return publisherRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить издательство по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Найдено"),
            @ApiResponse(responseCode = "404", description = "Не найдено")
    })
    public ResponseEntity<PublisherDto> getById(@PathVariable Integer id) {
        PublisherModel p = publisherRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Издательство не найдено"));
        return ResponseEntity.ok(toDto(p));
    }

    @PostMapping
    @Operation(summary = "Создать издательство")
    public ResponseEntity<PublisherDto> create(@Valid @RequestBody PublisherDto dto) {
        PublisherModel p = new PublisherModel();
        p.setName(dto.getName());
        p.setPhone(dto.getPhone());
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(publisherRepository.save(p)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить издательство")
    public ResponseEntity<PublisherDto> update(@PathVariable Integer id, @Valid @RequestBody PublisherDto dto) {
        PublisherModel p = publisherRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Издательство не найдено"));
        p.setName(dto.getName());
        p.setPhone(dto.getPhone());
        return ResponseEntity.ok(toDto(publisherRepository.save(p)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить издательство")
    @ApiResponse(responseCode = "204", description = "Удалено")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!publisherRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Издательство не найдено");
        }
        publisherRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private PublisherDto toDto(PublisherModel p) {
        PublisherDto dto = new PublisherDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPhone(p.getPhone());
        return dto;
    }
}