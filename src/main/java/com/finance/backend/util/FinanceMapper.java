package com.finance.backend.util;

import com.finance.backend.dto.RecordResponseDTO;
import com.finance.backend.dto.UserDTO;
import com.finance.backend.model.FinancialRecord;
import com.finance.backend.model.User;
import org.springframework.stereotype.Component;

@Component
public class FinanceMapper {

    public RecordResponseDTO toRecordResponseDTO(FinancialRecord record) {
        if (record == null) return null;
        
        RecordResponseDTO dto = new RecordResponseDTO();
        dto.setId(record.getId());
        dto.setAmount(record.getAmount());
        dto.setType(record.getType());
        dto.setCategory(record.getCategory());
        dto.setDate(record.getDate());
        dto.setNotes(record.getNotes());
        dto.setUserId(record.getUser() != null ? record.getUser().getId() : null);
        dto.setCreatedAt(record.getCreatedAt());
        dto.setUpdatedAt(record.getUpdatedAt());
        return dto;
    }

    public UserDTO toUserDTO(User user) {
        if (user == null) return null;

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole());
        dto.setActive(user.isActive());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        return dto;
    }
}
