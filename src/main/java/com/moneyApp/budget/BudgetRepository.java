package com.moneyApp.budget;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
interface BudgetRepository extends JpaRepository<Budget, Integer>
{

    Optional<Budget> findByRefNumber(String refNumber);
}
