package com.finance.backend.controller;

import com.finance.backend.dto.RecordRequestDTO;
import com.finance.backend.dto.RecordResponseDTO;
import com.finance.backend.service.RecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/records")
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Financial Records", description = "Endpoints for managing income and expenses")
public class RecordController {

    @Autowired
    private RecordService recordService;

    @GetMapping
    @Operation(summary = "List all financial records with filtering and pagination")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    public ResponseEntity<Page<RecordResponseDTO>> getAllRecords(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "date,desc") String sort) {
        
        String[] sortParams = sort.split(",");
        Sort.Direction direction = sortParams.length > 1 && sortParams[1].equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(direction, sortParams[0]));
        
        return ResponseEntity.ok(recordService.getAllRecords(type, category, startDate, endDate, keyword, pageRequest));
    }

    @PostMapping
    @Operation(summary = "Create a new financial record (Admin only)")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RecordResponseDTO> createRecord(@Valid @RequestBody RecordRequestDTO request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(recordService.createRecord(request, username));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing financial record (Admin only)")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RecordResponseDTO> updateRecord(@PathVariable Long id, @Valid @RequestBody RecordRequestDTO request) {
        return ResponseEntity.ok(recordService.updateRecord(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a financial record (Admin only)")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        recordService.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }
}
