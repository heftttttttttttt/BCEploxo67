package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.BookCopyDto;
import com.example.bceploxo67.model.BookCopyModel;
import com.example.bceploxo67.repository.BookCopyRepository;
import com.example.bceploxo67.repository.BookRepository;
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
@RequestMapping("/api/copies")
@Tag(name = "Копии книг", description = "CRUD операции с копиями")
public class BookCopyApiController {

    @Autowired private BookCopyRepository copyRepository;
    @Autowired private BookRepository bookRepository;

    @GetMapping
    @Operation(summary = "Получить все копии")
    public List<BookCopyDto> getAll() {
        return copyRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить копию по ID")
    @ApiResponse(responseCode = "200", description = "Найдена")
    public ResponseEntity<BookCopyDto> getById(@PathVariable Integer id) {
        BookCopyModel c = copyRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Копия не найдена"));
        return ResponseEntity.ok(toDto(c));
    }

    @PostMapping
    @Operation(summary = "Создать копию")
    public ResponseEntity<BookCopyDto> create(@Valid @RequestBody BookCopyDto dto) {
        BookCopyModel c = new BookCopyModel();
        c.setBook(bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Книга не найдена")));
        c.setStatus(dto.getStatus());
        c.setLocation(dto.getLocation());
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(copyRepository.save(c)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить копию")
    public ResponseEntity<BookCopyDto> update(@PathVariable Integer id, @Valid @RequestBody BookCopyDto dto) {
        BookCopyModel c = copyRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Копия не найдена"));
        c.setBook(bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Книга не найдена")));
        c.setStatus(dto.getStatus());
        c.setLocation(dto.getLocation());
        return ResponseEntity.ok(toDto(copyRepository.save(c)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить копию")
    @ApiResponse(responseCode = "204", description = "Удалена")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!copyRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Копия не найдена");
        }
        copyRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private BookCopyDto toDto(BookCopyModel c) {
        BookCopyDto dto = new BookCopyDto();
        dto.setId(c.getId());
        dto.setBookId(c.getBook() != null ? c.getBook().getId() : null);
        dto.setStatus(c.getStatus());
        dto.setLocation(c.getLocation());
        return dto;
    }
}