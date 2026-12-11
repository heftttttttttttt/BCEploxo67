package com.example.bceploxo67.api;

import com.example.bceploxo67.dto.FineDto;
import com.example.bceploxo67.model.FineModel;
import com.example.bceploxo67.repository.FineRepository;
import com.example.bceploxo67.repository.LoanRepository;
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
@RequestMapping("/api/fines")
@Tag(name = "Штрафы", description = "CRUD операции со штрафами")
public class FineApiController {

    @Autowired private FineRepository fineRepository;
    @Autowired private LoanRepository loanRepository;

    @GetMapping
    @Operation(summary = "Получить все штрафы")
    public List<FineDto> getAll() {
        return fineRepository.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить штраф по ID")
    @ApiResponse(responseCode = "200", description = "Найден")
    public ResponseEntity<FineDto> getById(@PathVariable Integer id) {
        FineModel f = fineRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Штраф не найден"));
        return ResponseEntity.ok(toDto(f));
    }

    @PostMapping
    @Operation(summary = "Создать штраф")
    public ResponseEntity<FineDto> create(@Valid @RequestBody FineDto dto) {
        FineModel f = new FineModel();
        applyDto(f, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(fineRepository.save(f)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить штраф")
    public ResponseEntity<FineDto> update(@PathVariable Integer id, @Valid @RequestBody FineDto dto) {
        FineModel f = fineRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Штраф не найден"));
        applyDto(f, dto);
        return ResponseEntity.ok(toDto(fineRepository.save(f)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить штраф")
    @ApiResponse(responseCode = "204", description = "Удалён")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!fineRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Штраф не найден");
        }
        fineRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyDto(FineModel f, FineDto dto) {
        f.setLoan(loanRepository.findById(dto.getLoanId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Выдача не найдена")));
        f.setAmount(dto.getAmount());
        f.setReason(dto.getReason());
        f.setAccrualDate(dto.getAccrualDate());
        f.setPaid(dto.getPaid());
    }

    private FineDto toDto(FineModel f) {
        FineDto dto = new FineDto();
        dto.setId(f.getId());
        dto.setLoanId(f.getLoan() != null ? f.getLoan().getId() : null);
        dto.setAmount(f.getAmount());
        dto.setReason(f.getReason());
        dto.setAccrualDate(f.getAccrualDate());
        dto.setPaid(f.getPaid());
        return dto;
    }
}