package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.LoanDto;
import com.example.bceploxo67.model.LoanModel;
import com.example.bceploxo67.repository.BookCopyRepository;
import com.example.bceploxo67.repository.LoanRepository;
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
@RequestMapping("/api/loans")
@Tag(name = "Выдачи", description = "CRUD операции с выдачами книг")
public class LoanApiController {

    @Autowired private LoanRepository loanRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private BookCopyRepository copyRepository;

    @GetMapping
    @Operation(summary = "Получить все выдачи")
    public List<LoanDto> getAll() {
        return loanRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить выдачу по ID")
    @ApiResponse(responseCode = "200", description = "Найдена")
    public ResponseEntity<LoanDto> getById(@PathVariable Integer id) {
        LoanModel l = loanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Выдача не найдена"));
        return ResponseEntity.ok(toDto(l));
    }

    @PostMapping
    @Operation(summary = "Создать выдачу")
    public ResponseEntity<LoanDto> create(@Valid @RequestBody LoanDto dto) {
        LoanModel l = new LoanModel();
        applyDto(l, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(loanRepository.save(l)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить выдачу")
    public ResponseEntity<LoanDto> update(@PathVariable Integer id, @Valid @RequestBody LoanDto dto) {
        LoanModel l = loanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Выдача не найдена"));
        applyDto(l, dto);
        return ResponseEntity.ok(toDto(loanRepository.save(l)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить выдачу")
    @ApiResponse(responseCode = "204", description = "Удалена")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!loanRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Выдача не найдена");
        }
        loanRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyDto(LoanModel l, LoanDto dto) {
        l.setUser(userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Пользователь не найден")));
        l.setCopy(copyRepository.findById(dto.getCopyId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Копия не найдена")));
        l.setLoanDate(dto.getLoanDate());
        l.setDueDate(dto.getDueDate());
        l.setReturnDate(dto.getReturnDate());
        l.setStatus(dto.getStatus() != null ? dto.getStatus() : "Активен");
    }

    private LoanDto toDto(LoanModel l) {
        LoanDto dto = new LoanDto();
        dto.setId(l.getId());
        dto.setUserId(l.getUser() != null ? l.getUser().getId() : null);
        dto.setCopyId(l.getCopy() != null ? l.getCopy().getId() : null);
        dto.setLoanDate(l.getLoanDate());
        dto.setDueDate(l.getDueDate());
        dto.setReturnDate(l.getReturnDate());
        dto.setStatus(l.getStatus());
        return dto;
    }
}