package devansh.financial_dashboard.controller;

import devansh.financial_dashboard.dto.DashboardResponse;
import devansh.financial_dashboard.service.DashboardService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // 🔹 Get overall summary (income, expense, balance)
    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    public ResponseEntity<DashboardResponse> getSummary() {
        return ResponseEntity.ok(dashboardService.getSummary());
    }

    // 🔹 Category-wise totals
    @GetMapping("/category-wise")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    public ResponseEntity<?> getCategoryWise() {
        return ResponseEntity.ok(dashboardService.getCategoryWiseSummary());
    }

    // 🔹 Monthly trends
    @GetMapping("/trends")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    public ResponseEntity<?> getTrends() {
        return ResponseEntity.ok(dashboardService.getMonthlyTrends());
    }
}