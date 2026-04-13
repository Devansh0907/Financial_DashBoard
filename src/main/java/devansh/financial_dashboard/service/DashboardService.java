package devansh.financial_dashboard.service;

import devansh.financial_dashboard.dto.DashboardResponse;
import devansh.financial_dashboard.entity.RecordType;
import devansh.financial_dashboard.repository.RecordRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private RecordRepository recordRepository;

    // ================= SUMMARY =================
    public DashboardResponse getSummary() {

        Double income = recordRepository.sumByType(RecordType.INCOME);
        Double expense = recordRepository.sumByType(RecordType.EXPENSE);

        // Handle null (important)
        if (income == null) income = 0.0;
        if (expense == null) expense = 0.0;

        return new DashboardResponse(
                income,
                expense,
                income - expense
        );
    }
}