package com.moneyApp.budget;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.catchThrowable;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BudgetServiceUnitTest
{
    @Mock
    private BudgetRepository mockBudgetRepo;

    @InjectMocks
    private BudgetService toTest;

    @Test
    void getBudgets_shouldReturnAllBudgets()
    {
//        given
            var budget1 = new Budget(LocalDate.now().getMonthValue(), LocalDate.now().getYear());
            var budget2 = new Budget(LocalDate.now().getMonthValue() + 1, LocalDate.now().getYear());
            var budget3 = new Budget(LocalDate.now().getMonthValue() - 2, LocalDate.now().getYear());

            var budgets = List.of(budget1, budget2, budget3);

            given(this.mockBudgetRepo.findAll()).willReturn(budgets);

//        system under test
//        var toTest = new BudgetService(this.mockBudgetRepo);

//        when
        var result = this.toTest.getBudgets();

//        then
        assertEquals(budgets.size(), result.size());
    }

    @Test
    void getBudgetsShouldReturnEmptyListWhenNoBudgetsFound()
    {
//        given

//        system under test
//        var toTest = new BudgetService(this.mockBudgetRepo);

//        when
        var result = this.toTest.getBudgets();

//        then
        assertTrue(result.isEmpty());
    }

    @Test
    void getByRefNumber_shouldReturnBudgetWhenFound()
    {
//        given
        var budget1 = new Budget(LocalDate.now().getMonthValue(), LocalDate.now().getYear());
        var refNumber = budget1.getRefNumber();

        given(this.mockBudgetRepo.findByRefNumber(anyString())).willReturn(Optional.of(budget1));

//        system under test
//        var toTest = new BudgetService(this.mockBudgetRepo);

//        when
        var result = this.toTest.getByRefNumber(refNumber);

//        then
        assertNotNull(result);
        verify(this.mockBudgetRepo).findByRefNumber(anyString());
    }

    @Test
    void getByRefNumber_shouldThrowExceptionWhenBudgetNotFound()
    {
//        given
        var refNumber = "xxx";

        given(this.mockBudgetRepo.findByRefNumber(anyString())).willReturn(Optional.empty());

//        system under test
//        var toTest = new BudgetService(this.mockBudgetRepo);

//        when
        var result = catchThrowable(() -> this.toTest.getByRefNumber(refNumber));

//        then
        assertThat(result)
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("Budget with given ref number not found!");
    }

}