package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import com.expensetracker.model.User;
import com.expensetracker.repository.UserRepository;
import com.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "http://localhost:3000")
public class ExpenseController {
    private final ExpenseService service;
    private final UserRepository userRepository;

    public ExpenseController(ExpenseService service, UserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @PostMapping("/{userId}")
    public Expense addExpense(@PathVariable Long userId, @RequestBody Expense expense) {
        Optional<User> user = userRepository.findById(userId);
        user.ifPresent(expense::setUser);
        return service.addExpense(expense);
    }

    @GetMapping("/{userId}")
    public List<Expense> getExpenses(@PathVariable Long userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.map(service::getExpensesByUser).orElse(List.of());
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) { service.deleteExpense(id); }
}
