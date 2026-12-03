package com.nayan.craft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    void rejectsNonPositiveAmount() {
        ExpenseSplitter splitter = new ExpenseSplitter();

        assertThrows(
                IllegalArgumentException.class,
                () -> splitter.addExpense("Alice", BigDecimal.ZERO, List.of("Alice", "Bob")));
        assertThrows(
                IllegalArgumentException.class,
                () -> splitter.addExpense("Alice", new BigDecimal("-10"), List.of("Alice", "Bob")));
    }

    @Test
    void rejectsEmptyOrNullParticipants() {
        ExpenseSplitter splitter = new ExpenseSplitter();

        assertThrows(
                IllegalArgumentException.class,
                () -> splitter.addExpense("Alice", new BigDecimal("100"), List.of()));
        assertThrows(
                IllegalArgumentException.class,
                () -> splitter.addExpense("Alice", new BigDecimal("100"), null));
    }

    @Test
    void rejectsBlankOrUnknownPayer() {
        ExpenseSplitter splitter = new ExpenseSplitter();

        assertThrows(
                IllegalArgumentException.class,
                () -> splitter.addExpense("  ", new BigDecimal("100"), List.of("Alice", "Bob")));
        assertThrows(
                IllegalArgumentException.class,
                () -> splitter.addExpense("Dave", new BigDecimal("100"), List.of("Alice", "Bob")));
    }

    @Test
    void computesMinimalSettlementTransactions() {
        ExpenseSplitter splitter = new ExpenseSplitter();

        splitter.addExpense("Alice", new BigDecimal("300"), List.of("Alice", "Bob", "Charlie"));
        splitter.addExpense("Bob", new BigDecimal("150"), List.of("Alice", "Bob", "Charlie"));

        List<ExpenseSplitter.Settlement> settlements = splitter.settle();

        assertEquals(1, settlements.size());
        ExpenseSplitter.Settlement only = settlements.get(0);
        assertEquals("Charlie", only.from());
        assertEquals("Alice", only.to());
        assertEquals(0, new BigDecimal("150.00").compareTo(only.amount()));
    }

    @Test
    void settlesMultiPersonGroupWithMinimalTransfers() {
        ExpenseSplitter splitter = new ExpenseSplitter();

        splitter.addExpense("Alice", new BigDecimal("300"), List.of("Alice", "Bob", "Charlie"));
        splitter.addExpense("Dave", new BigDecimal("100"), List.of("Charlie", "Dave"));

        List<ExpenseSplitter.Settlement> settlements = splitter.settle();

        assertEquals(3, settlements.size());
        BigDecimal totalTransferred = settlements.stream()
                .map(ExpenseSplitter.Settlement::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        assertEquals(0, new BigDecimal("250.00").compareTo(totalTransferred));
    }
}
