package devansh.financial_dashboard.dto;

import devansh.financial_dashboard.entity.RecordType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecordResponse {

    private Long id;
    private Double amount;
    private RecordType type;     // INCOME / EXPENSE
    private String category;
    private LocalDate date;
    private String notes;

    // Optional (useful for multi-user systems)
    private String username;
}