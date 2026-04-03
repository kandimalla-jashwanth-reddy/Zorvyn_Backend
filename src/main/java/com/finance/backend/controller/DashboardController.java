package com.finance.backend.controller;

import com.finance.backend.dto.RecordResponseDTO;
import com.finance.backend.repository.RecordRepository;
import com.finance.backend.util.FinanceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/dashboard")
@CrossOrigin(origins = "*", maxAge = 3600)
public class DashboardController {

    @Autowired
    private RecordRepository recordRepository;

    @Autowired
    private FinanceMapper financeMapper;

    @GetMapping("/summary")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getSummary() {
        BigDecimal totalIncome = recordRepository.getTotalIncome();
        BigDecimal totalExpense = recordRepository.getTotalExpense();
        
        if (totalIncome == null) totalIncome = BigDecimal.ZERO;
        if (totalExpense == null) totalExpense = BigDecimal.ZERO;

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalIncome", totalIncome);
        summary.put("totalExpense", totalExpense);
        summary.put("netBalance", totalIncome.subtract(totalExpense));

        return ResponseEntity.ok(summary);
    }

    @GetMapping("/categories")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    public ResponseEntity<List<Object[]>> getCategoryWiseTotals() {
        return ResponseEntity.ok(recordRepository.getCategoryWiseTotals());
    }

    @GetMapping("/recent")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    public ResponseEntity<List<RecordResponseDTO>> getRecentActivity() {
        return ResponseEntity.ok(recordRepository.findTop10ByOrderByDateDesc().stream()
                .map(financeMapper::toRecordResponseDTO)
                .collect(Collectors.toList()));
    }

    @GetMapping("/trends")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    public ResponseEntity<List<Object[]>> getTrends() {
        return ResponseEntity.ok(recordRepository.getMonthlyTrends());
    }
}
