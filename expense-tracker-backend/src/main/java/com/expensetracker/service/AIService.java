package com.expensetracker.service;

import com.expensetracker.model.Expense;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AIService {

    public String predictCategory(String title) {
        title = title.toLowerCase();
        if(title.contains("restaurant") || title.contains("dining")) return "Food";
        if(title.contains("uber") || title.contains("bus") || title.contains("taxi")) return "Transport";
        if(title.contains("movie") || title.contains("netflix")) return "Entertainment";
        return "Others";
    }

    public double predictNextMonthBudget(List<Expense> expenses) {
        return expenses.stream().mapToDouble(Expense::getAmount).sum() * 1.05;
    }

    public String spendingInsight(List<Expense> expenses) {
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        return "You spent a total of ₹" + total + " this month. Estimated next month: ₹" + (total * 1.05);
    }
}
