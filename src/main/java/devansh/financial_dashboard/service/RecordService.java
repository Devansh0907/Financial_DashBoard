package devansh.financial_dashboard.service;

import devansh.financial_dashboard.dto.RecordRequest;
import devansh.financial_dashboard.entity.FinancialRecord;
import devansh.financial_dashboard.entity.RecordType;
import devansh.financial_dashboard.entity.User;
import devansh.financial_dashboard.repository.RecordRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RecordService {

    @Autowired
    private RecordRepository recordRepository;

    // ================= CREATE =================
    public FinancialRecord createRecord(RecordRequest request, User user) {

        FinancialRecord record = new FinancialRecord();
        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDate(request.getDate());
        record.setNotes(request.getNotes());
        record.setUser(user);

        return recordRepository.save(record);
    }

    // ================= GET ALL =================
    public List<FinancialRecord> getAllRecords() {
        return recordRepository.findAll();
    }

    // ================= GET BY ID =================
    public FinancialRecord getRecordById(Long id) {
        return recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));
    }

    // ================= UPDATE =================
    public FinancialRecord updateRecord(Long id, RecordRequest request) {

        FinancialRecord record = getRecordById(id);

        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDate(request.getDate());
        record.setNotes(request.getNotes());

        return recordRepository.save(record);
    }

    // ================= DELETE =================
    public void deleteRecord(Long id) {
        FinancialRecord record = getRecordById(id);
        recordRepository.delete(record);
    }

    // ================= FILTER =================
    public List<FinancialRecord> filterRecords(
            RecordType type,
            String category,
            LocalDate startDate,
            LocalDate endDate
    ) {

        return recordRepository.filterRecords(type, category, startDate, endDate);
    }
}