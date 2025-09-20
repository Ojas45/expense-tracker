package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import com.expensetracker.model.User;
import com.expensetracker.repository.UserRepository;
import com.expensetracker.service.AIService;
import com.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:3000")
public class AIController {

    private final AIService aiService;
    private final ExpenseService expenseService;
    private final UserRepository userRepository;

    public AIController(AIService aiService, ExpenseService expenseService, UserRepository userRepository) {
        this.aiService = aiService;
        this.expenseService = expenseService;
        this.userRepository = userRepository;
    }

    @PostMapping("/predict-category")
    public String predictCategory(@RequestBody String title) {
        return aiService.predictCategory(title);
    }

    @GetMapping("/predict-budget/{userId}")
    public double predictBudget(@PathVariable Long userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.map(u -> aiService.predictNextMonthBudget(expenseService.getExpensesByUser(u))).orElse(0.0);
    }

    @GetMapping("/insight/{userId}")
    public String spendingInsight(@PathVariable Long userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.map(u -> aiService.spendingInsight(expenseService.getExpensesByUser(u)))
                .orElse("No data available");
    }
}
