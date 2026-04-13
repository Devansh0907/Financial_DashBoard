package devansh.financial_dashboard.repository;

import devansh.financial_dashboard.entity.FinancialRecord;
import devansh.financial_dashboard.entity.RecordType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RecordRepository extends JpaRepository<FinancialRecord, Long> {

    // Basic filters
    List<FinancialRecord> findByType(RecordType type);

    List<FinancialRecord> findByCategory(String category);

    List<FinancialRecord> findByDateBetween(LocalDate startDate, LocalDate endDate);

    // Combined filters
    List<FinancialRecord> findByTypeAndCategory(RecordType type, String category);

    List<FinancialRecord> findByTypeAndDateBetween(
            RecordType type,
            LocalDate startDate,
            LocalDate endDate
    );

    List<FinancialRecord> findByCategoryAndDateBetween(
            String category,
            LocalDate startDate,
            LocalDate endDate
    );

    List<FinancialRecord> findByTypeAndCategoryAndDateBetween(
            RecordType type,
            String category,
            LocalDate startDate,
            LocalDate endDate
    );

    // Aggregation (IMPORTANT for dashboard)
    @Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type = :type")
    Double sumByType(@Param("type") RecordType type);
}