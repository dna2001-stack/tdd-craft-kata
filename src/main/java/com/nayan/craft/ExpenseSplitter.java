package com.nayan.craft;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExpenseSplitter {

    public record Settlement(String from, String to, BigDecimal amount) {}

    private static final class BalanceEntry {
        private final String person;
        private BigDecimal remaining;

        private BalanceEntry(String person, BigDecimal remaining) {
            this.person = person;
            this.remaining = remaining;
        }
    }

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

    public List<Settlement> settle() {
        List<BalanceEntry> creditors = new ArrayList<>();
        List<BalanceEntry> debtors = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> entry : balances.entrySet()) {
            int comparison = entry.getValue().compareTo(BigDecimal.ZERO);
            if (comparison > 0) {
                creditors.add(new BalanceEntry(entry.getKey(), entry.getValue()));
            } else if (comparison < 0) {
                debtors.add(new BalanceEntry(entry.getKey(), entry.getValue().negate()));
            }
        }
        Comparator<BalanceEntry> largestFirst =
                Comparator.comparing((BalanceEntry e) -> e.remaining).reversed();
        creditors.sort(largestFirst);
        debtors.sort(largestFirst);

        return matchSettlements(debtors, creditors);
    }

    private List<Settlement> matchSettlements(List<BalanceEntry> debtors, List<BalanceEntry> creditors) {
        List<Settlement> settlements = new ArrayList<>();
        int debtorIndex = 0;
        int creditorIndex = 0;
        while (debtorIndex < debtors.size() && creditorIndex < creditors.size()) {
            BalanceEntry debtor = debtors.get(debtorIndex);
            BalanceEntry creditor = creditors.get(creditorIndex);
            BigDecimal transfer = debtor.remaining.min(creditor.remaining);
            settlements.add(new Settlement(debtor.person, creditor.person, transfer));

            debtor.remaining = debtor.remaining.subtract(transfer);
            creditor.remaining = creditor.remaining.subtract(transfer);
            if (debtor.remaining.compareTo(BigDecimal.ZERO) == 0) {
                debtorIndex++;
            }
            if (creditor.remaining.compareTo(BigDecimal.ZERO) == 0) {
                creditorIndex++;
            }
        }
        return settlements;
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
