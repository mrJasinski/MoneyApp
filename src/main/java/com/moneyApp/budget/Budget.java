package com.moneyApp.budget;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "budgets")
class Budget
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String refNumber;
    private int month;
    private int year;

    Budget()
    {
    }

    Budget(final int month, final int year)
    {
        this.month = month;
        this.year = year;
        this.refNumber = generateRefNumber(month, year);
    }

    String generateRefNumber(int month, int year)
    {
        return String.format("%s%s%s", month, year, LocalDateTime.now().hashCode());
    }

    public int getId()
    {
        return this.id;
    }

    public String getRefNumber()
    {
        return this.refNumber;
    }

    public int getMonth()
    {
        return this.month;
    }

    public int getYear()
    {
        return this.year;
    }
}
