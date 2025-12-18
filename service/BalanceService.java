package service;

import model.User;

import java.util.HashMap;
import java.util.Map;

public class BalanceService {

    // balances[A][B] = amount -> B owes A
    private final Map<User, Map<User, Double>> balances = new HashMap<>();

    /**
     * Add balance: debtor owes creditor amount
     */
    public void addBalance(User creditor, User debtor, double amount) {
        if (creditor.equals(debtor) || amount <= 0) {
            return;
        }

        balances.putIfAbsent(creditor, new HashMap<>());
        Map<User, Double> creditorMap = balances.get(creditor);

        creditorMap.put(debtor, creditorMap.getOrDefault(debtor, 0.0) + amount);
    }

    /**
     * Get full balance sheet
     */
    public Map<User, Map<User, Double>> getBalances() {
        return balances;
    }

    /**
     * Print balances in readable form
     */
    public void showBalances() {
        boolean isEmpty = true;

        for (Map.Entry<User, Map<User, Double>> creditorEntry : balances.entrySet()) {
            User creditor = creditorEntry.getKey();

            for (Map.Entry<User, Double> debtorEntry : creditorEntry.getValue().entrySet()) {
                double amount = debtorEntry.getValue();

                if (amount > 0) {
                    System.out.println(
                            debtorEntry.getKey().getName() +
                                    " owes " +
                                    creditor.getName() +
                                    " : ₹" +
                                    String.format("%.2f", amount));
                    isEmpty = false;
                }
            }
        }

        if (isEmpty) {
            System.out.println("No balances to show.");
        }
    }

    /**
     * Simplify balances by cancelling intermediate debts
     */
    public void simplifyBalances() {
        Map<User, Double> netBalance = new HashMap<>();

        // Step 1: Calculate net balance for each user
        for (Map.Entry<User, Map<User, Double>> creditorEntry : balances.entrySet()) {
            User creditor = creditorEntry.getKey();

            for (Map.Entry<User, Double> debtorEntry : creditorEntry.getValue().entrySet()) {
                User debtor = debtorEntry.getKey();
                double amount = debtorEntry.getValue();

                netBalance.put(creditor,
                        netBalance.getOrDefault(creditor, 0.0) + amount);

                netBalance.put(debtor,
                        netBalance.getOrDefault(debtor, 0.0) - amount);
            }
        }

        // Step 2: Separate creditors and debtors
        Map<User, Double> creditors = new HashMap<>();
        Map<User, Double> debtors = new HashMap<>();

        for (Map.Entry<User, Double> entry : netBalance.entrySet()) {
            if (entry.getValue() > 0) {
                creditors.put(entry.getKey(), entry.getValue());
            } else if (entry.getValue() < 0) {
                debtors.put(entry.getKey(), -entry.getValue());
            }
        }

        // Step 3: Clear old balances
        balances.clear();

        // Step 4: Match debtors to creditors
        for (Map.Entry<User, Double> debtorEntry : debtors.entrySet()) {
            User debtor = debtorEntry.getKey();
            double debtAmount = debtorEntry.getValue();

            for (Map.Entry<User, Double> creditorEntry : creditors.entrySet()) {
                if (debtAmount == 0)
                    break;

                User creditor = creditorEntry.getKey();
                double creditAmount = creditorEntry.getValue();

                if (creditAmount == 0)
                    continue;

                double settled = Math.min(debtAmount, creditAmount);

                addBalance(creditor, debtor, settled);

                debtAmount -= settled;
                creditorEntry.setValue(creditAmount - settled);
            }
        }
    }

    /**
     * Settle dues between two users
     */
    public void settleUp(User user1, User user2) {
        if (balances.containsKey(user1)) {
            balances.get(user1).remove(user2);
        }
        if (balances.containsKey(user2)) {
            balances.get(user2).remove(user1);
        }
    }
}
