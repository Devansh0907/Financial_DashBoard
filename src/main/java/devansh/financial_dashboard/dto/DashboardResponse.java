package devansh.financial_dashboard.dto;

import lombok.*;

import java.util.Map;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {

    private Double totalIncome;
    private Double totalExpense;
    private Double netBalance;

    public DashboardResponse(Double income, Double expense, Double net) {
        this.totalIncome = income;
        this.totalExpense = expense;
        this.netBalance = net;
    }
}