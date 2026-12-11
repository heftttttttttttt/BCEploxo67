package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.ReservationDto;
import com.example.bceploxo67.model.ReservationModel;
import com.example.bceploxo67.repository.BookRepository;
import com.example.bceploxo67.repository.ReservationRepository;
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
@RequestMapping("/api/reservations")
@Tag(name = "Брони", description = "CRUD операции с бронями")
public class ReservationApiController {

    @Autowired private ReservationRepository reservationRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private BookRepository bookRepository;

    @GetMapping
    @Operation(summary = "Получить все брони")
    public List<ReservationDto> getAll() {
        return reservationRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить бронь по ID")
    @ApiResponse(responseCode = "200", description = "Найдена")
    public ResponseEntity<ReservationDto> getById(@PathVariable Integer id) {
        ReservationModel r = reservationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Бронь не найдена"));
        return ResponseEntity.ok(toDto(r));
    }

    @PostMapping
    @Operation(summary = "Создать бронь")
    public ResponseEntity<ReservationDto> create(@Valid @RequestBody ReservationDto dto) {
        ReservationModel r = new ReservationModel();
        applyDto(r, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(reservationRepository.save(r)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить бронь")
    public ResponseEntity<ReservationDto> update(@PathVariable Integer id, @Valid @RequestBody ReservationDto dto) {
        ReservationModel r = reservationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Бронь не найдена"));
        applyDto(r, dto);
        return ResponseEntity.ok(toDto(reservationRepository.save(r)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить бронь")
    @ApiResponse(responseCode = "204", description = "Удалена")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Бронь не найдена");
        }
        reservationRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyDto(ReservationModel r, ReservationDto dto) {
        r.setUser(userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Пользователь не найден")));
        r.setBook(bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Книга не найдена")));
        r.setReservationDate(dto.getReservationDate());
        r.setStatus(dto.getStatus() != null ? dto.getStatus() : "Активен");
    }

    private ReservationDto toDto(ReservationModel r) {
        ReservationDto dto = new ReservationDto();
        dto.setId(r.getId());
        dto.setUserId(r.getUser() != null ? r.getUser().getId() : null);
        dto.setBookId(r.getBook() != null ? r.getBook().getId() : null);
        dto.setReservationDate(r.getReservationDate());
        dto.setStatus(r.getStatus());
        return dto;
    }
}