package devansh.financial_dashboard.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import devansh.financial_dashboard.entity.RecordType;
import java.time.LocalDate;

@Entity
@Table(name = "financial_records")
@Getter
@Setter
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RecordType type; // INCOME / EXPENSE

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private LocalDate date;

    private String notes;

    // 🔹 Relationship with User
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}