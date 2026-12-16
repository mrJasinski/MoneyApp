package com.moneyApp.budget;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
class BudgetService
{
    private final BudgetRepository budgetRepo;

    BudgetService(final BudgetRepository budgetRepo)
    {
        this.budgetRepo = budgetRepo;
    }

    List<Budget> getBudgets()
    {
        return this.budgetRepo.findAll();
    }

    Budget getByRefNumber(final String refNumber)
    {
        return this.budgetRepo.findByRefNumber(refNumber)
                .orElseThrow(() -> new NoSuchElementException("Budget with given ref number not found!"));
    }

    Budget createBudget(final Budget toAdd)
    {
        return this.budgetRepo.save(toAdd);
    }

    void updateBudget()
    {

    }

    void deleteBudgetByRefNumber(final String refNumber)
    {
        var toDelete = getByRefNumber(refNumber);

        this.budgetRepo.delete(toDelete);
    }

    Budget getById(final int budgetId)
    {
        return this.budgetRepo.findById(budgetId)
                .orElseThrow(() -> new NoSuchElementException("Budget with given id not found!"));
    }
}
