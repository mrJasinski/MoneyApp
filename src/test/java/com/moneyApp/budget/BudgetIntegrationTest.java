package com.moneyApp.budget;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ActiveProfiles("test")
@Testcontainers
@SpringBootTest
class BudgetIntegrationTest
{
    @Container
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17")
                                            .withDatabaseName("moneyApp")
                                            .withUsername("test")
                                            .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry)
    {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);

        registry.add("spring.datasource.username", postgres::getUsername);

        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private BudgetService budgetService;

    @Test
    void createBudget_shouldSaveGivenBudgetToDatabase()
    {
//        given
        var budget1 = new Budget(LocalDate.now().getMonthValue(), LocalDate.now().getYear());

//        system under test

//        when
        var result = this.budgetService.createBudget(budget1);

        var retrieved = this.budgetService.getById(result.getId());

//        then
        assertNotNull(result);
        assertEquals(result.getId(), retrieved.getId());
    }
}
