package com.moneyApp.budget;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/budgets")
class BudgetController
{
    private final BudgetService budgetService;

    BudgetController(final BudgetService budgetService)
    {
        this.budgetService = budgetService;
    }

    @GetMapping
    ResponseEntity<?> getBudgets()
    {
        return ResponseEntity.ok(this.budgetService.getBudgets());
    }

    @PostMapping("/add")
    ResponseEntity<?> addBudget(@RequestBody Budget toAdd)
    {
        return ResponseEntity.ok(this.budgetService.createBudget(toAdd));
    }

    @PutMapping("/{refNumber}")
    ResponseEntity<?> updateBudget(@PathVariable String refNumber)
    {
        return ResponseEntity.ok(("Budget updated!"));
    }

    @DeleteMapping("/{refNumber}")
    ResponseEntity<?> deleteBudget(@PathVariable String refNumber)
    {
        this.budgetService.deleteBudgetByRefNumber(refNumber);

        return ResponseEntity.noContent().build();
    }
}
