package com.finance.backend.repository;

import com.finance.backend.model.FinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

import java.math.BigDecimal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface RecordRepository extends JpaRepository<FinancialRecord, Long> {
    Page<FinancialRecord> findByCategory(String category, Pageable pageable);
    Page<FinancialRecord> findByType(String type, Pageable pageable);
    Page<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end, Pageable pageable);
    Page<FinancialRecord> findByNotesContainingIgnoreCase(String keyword, Pageable pageable);
    List<FinancialRecord> findTop10ByOrderByDateDesc();
    
    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.type = 'INCOME'")
    BigDecimal getTotalIncome();

    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.type = 'EXPENSE'")
    BigDecimal getTotalExpense();

    @Query("SELECT f.category, SUM(f.amount) FROM FinancialRecord f GROUP BY f.category")
    List<Object[]> getCategoryWiseTotals();

    @Query(value = "SELECT FORMATDATETIME(f.date, 'yyyy-MM') as month, f.type, SUM(f.amount) " +
                   "FROM financial_records f GROUP BY month, f.type", nativeQuery = true)
    List<Object[]> getMonthlyTrends();
}
