package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.BookDto;
import com.example.bceploxo67.model.BookModel;
import com.example.bceploxo67.repository.AuthorRepository;
import com.example.bceploxo67.repository.BookRepository;
import com.example.bceploxo67.repository.GenreRepository;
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
@RequestMapping("/api/books")
@Tag(name = "Книги", description = "CRUD операции с книгами")
public class BookApiController {

    @Autowired private BookRepository bookRepository;
    @Autowired private AuthorRepository authorRepository;
    @Autowired private GenreRepository genreRepository;
    @Autowired private PublisherRepository publisherRepository;

    @GetMapping
    @Operation(summary = "Получить все книги")
    public List<BookDto> getAll() {
        return bookRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить книгу по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Найдена"),
            @ApiResponse(responseCode = "404", description = "Не найдена")
    })
    public ResponseEntity<BookDto> getById(@PathVariable Integer id) {
        BookModel book = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга не найдена"));
        return ResponseEntity.ok(toDto(book));
    }

    @PostMapping
    @Operation(summary = "Создать книгу")
    public ResponseEntity<BookDto> create(@Valid @RequestBody BookDto dto) {
        BookModel book = new BookModel();
        applyDto(book, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(bookRepository.save(book)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить книгу")
    public ResponseEntity<BookDto> update(@PathVariable Integer id, @Valid @RequestBody BookDto dto) {
        BookModel book = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга не найдена"));
        applyDto(book, dto);
        return ResponseEntity.ok(toDto(bookRepository.save(book)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить книгу")
    @ApiResponse(responseCode = "204", description = "Удалена")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!bookRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга не найдена");
        }
        bookRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyDto(BookModel book, BookDto dto) {
        book.setTitle(dto.getTitle());
        book.setAuthor(authorRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Автор не найден")));
        book.setGenre(genreRepository.findById(dto.getGenreId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Жанр не найден")));
        book.setPublisher(publisherRepository.findById(dto.getPublisherId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Издательство не найдено")));
        book.setPageCount(dto.getPageCount());
        book.setPublicationYear(dto.getPublicationYear());
        book.setDescription(dto.getDescription());
        book.setImageUrl(dto.getImageUrl());
    }

    private BookDto toDto(BookModel b) {
        BookDto dto = new BookDto();
        dto.setId(b.getId());
        dto.setTitle(b.getTitle());
        dto.setAuthorId(b.getAuthor() != null ? b.getAuthor().getId() : null);
        dto.setGenreId(b.getGenre() != null ? b.getGenre().getId() : null);
        dto.setPublisherId(b.getPublisher() != null ? b.getPublisher().getId() : null);
        dto.setPageCount(b.getPageCount());
        dto.setPublicationYear(b.getPublicationYear());
        dto.setDescription(b.getDescription());
        dto.setImageUrl(b.getImageUrl());
        return dto;
    }
}