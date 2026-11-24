package org.example;

import opg.example.Transaction;
import opg.example.TransactionAnalyzer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static opg.example.TransactionAnalyzer.*;

public class TransactionAnalyzerTest {
    @Test
    public void testCalculateTotalBalance() {
        // Створення тестових даних
        Transaction transaction1 = new Transaction("2023-01-01", 100.0, "Дохід");
        Transaction transaction2 = new Transaction("2023-01-02", -50.0, "Витрата");
        Transaction transaction3 = new Transaction("2023-01-03", 150.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);

        // Створення екземпляру TransactionAnalyzer з тестовими даними
        // Виклик методу, який потрібно протестувати
        double result = calculateTotalBalance(transactions);

        // Перевірка результату
        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }
    @Test
    public void testCountTransactionsByMonth() {
        // Підготовка тестових даних
        Transaction transaction1 = new Transaction("01-02-2023", 50.0, "Дохід");
        Transaction transaction2 = new Transaction("15-02-2023", -20.0, "Витрата");
        Transaction transaction3 = new Transaction("05-03-2023", 100.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);

        // Створення екземпляру TransactionAnalyzer з тестовими даними

        int countFeb = countTransactionsByMonth(transactions, "02-2023");
        int countMar = countTransactionsByMonth(transactions, "03-2023");

        // Перевірка результатів
        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }
    @Test
    public void testFindTopExpenses(){
        // Підготовка тестових даних
        List<Transaction> transactions = List.of(
                new Transaction("02-12-2023", -900.0, "Витрата 1"),
                new Transaction("02-12-2023", -200.0, "Витрата 2"),
                new Transaction("02-12-2023", -400.0, "Витрата 3"),
                new Transaction("02-12-2023", -300.0, "Витрата 4"),
                new Transaction("02-12-2023", -500.0, "Витрата 5"),
                new Transaction("02-12-2023", -600.0, "Витрата 6"),
                new Transaction("02-12-2023", -700.0, "Витрата 7"),
                new Transaction("02-12-2023", -100.0, "Витрата 8"),
                new Transaction("02-12-2023", -800.0, "Витрата 9"),
                new Transaction("02-12-2023", -1000.0, "Витрата 10"),
                new Transaction("02-12-2023", -1100.0, "Витрата 11"),
                new Transaction("02-12-2023", -1200.0, "Витрата 12")
        );

        List<Transaction> topExpenses =findTopExpenses(transactions);

        Assertions.assertEquals(10, topExpenses.size(), "Має повертатися рівно 10 найбільших витрат");
        Assertions.assertEquals(-1200.0, topExpenses.get(0).getAmount());
        Assertions.assertEquals(-300.0, topExpenses.get(9).getAmount());
    }
    @Test
    public void testFindHighestAndLowestExpenses(){
        List<Transaction> transactions = List.of(
            new Transaction("01-03-2023", -500.0, "Витрата 1"),
            new Transaction("15-03-2023", -120.0, "Витрата 2"),
            new Transaction("31-03-2023", -5.0, "Витрата 3"),
            new Transaction("10-03-2023", 1000.0, "Дохід"),
            new Transaction("28-02-2023", -9999.0, "До періоду"),
            new Transaction("01-04-2023", -1.0, "Після періоду")
        );


        ExpenseRange result = findHighestAndLowestExpenses(transactions, "01-03-2023", "31-03-2023");

        Assertions.assertEquals(-500.0, result.highest().getAmount(), "Найбільша витрата визначена неправильно");
        Assertions.assertEquals(-5.0, result.lowest().getAmount(), "Найменша витрата визначена неправильно");
    }
}

