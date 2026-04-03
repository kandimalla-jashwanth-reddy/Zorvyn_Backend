package com.finance.backend.service;

import com.finance.backend.dto.RecordRequestDTO;
import com.finance.backend.dto.RecordResponseDTO;
import com.finance.backend.model.FinancialRecord;
import com.finance.backend.model.User;
import com.finance.backend.repository.RecordRepository;
import com.finance.backend.repository.UserRepository;
import com.finance.backend.util.FinanceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@Service
public class RecordService {

    @Autowired
    private RecordRepository recordRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FinanceMapper financeMapper;

    public Page<RecordResponseDTO> getAllRecords(String type, String category, LocalDate startDate, LocalDate endDate, String keyword, Pageable pageable) {
        Page<FinancialRecord> records;
        
        if (type != null) {
            records = recordRepository.findByType(type, pageable);
        } else if (category != null) {
            records = recordRepository.findByCategory(category, pageable);
        } else if (startDate != null && endDate != null) {
            records = recordRepository.findByDateBetween(startDate, endDate, pageable);
        } else if (keyword != null) {
            records = recordRepository.findByNotesContainingIgnoreCase(keyword, pageable);
        } else {
            records = recordRepository.findAll(pageable);
        }

        return records.map(financeMapper::toRecordResponseDTO);
    }

    @Transactional
    public RecordResponseDTO createRecord(RecordRequestDTO request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        FinancialRecord record = FinancialRecord.builder()
                .amount(request.getAmount())
                .type(request.getType())
                .category(request.getCategory())
                .date(request.getDate())
                .notes(request.getNotes())
                .user(user)
                .build();

        return financeMapper.toRecordResponseDTO(recordRepository.save(record));
    }

    @Transactional
    public RecordResponseDTO updateRecord(Long id, RecordRequestDTO request) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));

        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDate(request.getDate());
        record.setNotes(request.getNotes());

        return financeMapper.toRecordResponseDTO(recordRepository.save(record));
    }

    @Transactional
    public void deleteRecord(Long id) {
        if (!recordRepository.existsById(id)) {
            throw new RuntimeException("Record not found with id: " + id);
        }
        recordRepository.deleteById(id);
    }
}
