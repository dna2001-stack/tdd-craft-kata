package com.nayan.craft;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExpenseSplitter {

    private final Map<String, BigDecimal> balances = new LinkedHashMap<>();

    public void addExpense(String payer, BigDecimal amount, List<String> participants) {
        validateExpense(payer, amount, participants);
        BigDecimal share = amount.divide(BigDecimal.valueOf(participants.size()), 2, RoundingMode.HALF_UP);
        balances.merge(payer, amount, BigDecimal::add);
        for (String participant : participants) {
            balances.merge(participant, share.negate(), BigDecimal::add);
        }
    }

    public Map<String, BigDecimal> getBalances() {
        return Collections.unmodifiableMap(balances);
    }

    private void validateExpense(String payer, BigDecimal amount, List<String> participants) {
        if (payer == null || payer.isBlank()) {
            throw new IllegalArgumentException("Payer must not be blank");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Expense amount must be greater than zero");
        }
        if (participants == null || participants.isEmpty()) {
            throw new IllegalArgumentException("Participants must not be empty");
        }
        if (!participants.contains(payer)) {
            throw new IllegalArgumentException("Payer must be part of participants: " + payer);
        }
    }
}
