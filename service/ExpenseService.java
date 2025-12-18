package service;

import model.Expense;
import model.User;
import strategy.EqualSplitStrategy;
import strategy.ExactSplitStrategy;
import strategy.PercentageSplitStrategy;
import strategy.SplitStrategy;
import util.SplitType;
import util.ValidationUtil;

import java.util.HashMap;
import java.util.Map;

public class ExpenseService {

    private final BalanceService balanceService;
    private final Map<SplitType, SplitStrategy> strategyMap = new HashMap<>();

    public ExpenseService(BalanceService balanceService) {
        this.balanceService = balanceService;

        // Register split strategies
        strategyMap.put(SplitType.EQUAL, new EqualSplitStrategy());
        strategyMap.put(SplitType.EXACT, new ExactSplitStrategy());
        strategyMap.put(SplitType.PERCENTAGE, new PercentageSplitStrategy());
    }

    /**
     * Add an expense and update balances
     */
    public void addExpense(Expense expense) {

        // ================= VALIDATION =================
        if (expense.getSplitType() == SplitType.EXACT) {
            ValidationUtil.validateExactSplit(
                    expense.getAmount(),
                    expense.getSplitDetails());
        }

        if (expense.getSplitType() == SplitType.PERCENTAGE) {
            ValidationUtil.validatePercentageSplit(
                    expense.getSplitDetails());
        }

        // ================= SPLIT CALCULATION =================
        SplitStrategy strategy = strategyMap.get(expense.getSplitType());

        Map<User, Double> splits = strategy.calculateSplits(
                expense.getAmount(),
                expense.getParticipants(),
                expense.getSplitDetails());

        // ================= BALANCE UPDATE =================
        User paidBy = expense.getPaidBy();

        for (Map.Entry<User, Double> entry : splits.entrySet()) {
            User participant = entry.getKey();
            double amountOwed = entry.getValue();

            // Skip payer's own share
            if (participant.equals(paidBy))
                continue;

            // participant owes paidBy
            balanceService.addBalance(paidBy, participant, amountOwed);
        }
    }
}
