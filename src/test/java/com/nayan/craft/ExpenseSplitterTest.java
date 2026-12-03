package com.nayan.craft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ExpenseSplitterTest {

    @Test
    void splitsSingleExpenseEquallyAmongParticipants() {
        ExpenseSplitter splitter = new ExpenseSplitter();

        splitter.addExpense("Alice", new BigDecimal("300"), List.of("Alice", "Bob", "Charlie"));
        Map<String, BigDecimal> balances = splitter.getBalances();

        assertEquals(0, new BigDecimal("200.00").compareTo(balances.get("Alice")));
        assertEquals(0, new BigDecimal("-100.00").compareTo(balances.get("Bob")));
        assertEquals(0, new BigDecimal("-100.00").compareTo(balances.get("Charlie")));
    }

    @Test
    void accumulatesMultipleExpensesAcrossDifferentPayers() {
        ExpenseSplitter splitter = new ExpenseSplitter();

        splitter.addExpense("Alice", new BigDecimal("300"), List.of("Alice", "Bob", "Charlie"));
        splitter.addExpense("Bob", new BigDecimal("150"), List.of("Alice", "Bob", "Charlie"));
        Map<String, BigDecimal> balances = splitter.getBalances();

        assertEquals(0, new BigDecimal("150.00").compareTo(balances.get("Alice")));
        assertEquals(0, BigDecimal.ZERO.compareTo(balances.get("Bob")));
        assertEquals(0, new BigDecimal("-150.00").compareTo(balances.get("Charlie")));
    }
}
