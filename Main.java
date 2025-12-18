import model.User;
import model.Group;
import model.Expense;
import service.BalanceService;
import service.ExpenseService;
import util.SplitType;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // Create users
        User u1 = new User("U1", "Alice");
        User u2 = new User("U2", "Bob");
        User u3 = new User("U3", "Charlie");

        // Create group
        Group trip = new Group("G1", "Goa Trip");
        trip.addMember(u1);
        trip.addMember(u2);
        trip.addMember(u3);

        // Initialize services
        BalanceService balanceService = new BalanceService();
        ExpenseService expenseService = new ExpenseService(balanceService);

        // ================= EQUAL SPLIT =================
        System.out.println("=== Adding Equal Split Expense ===");

        Expense expense1 = new Expense(
                "E1",
                u1,
                600,
                Arrays.asList(u1, u2, u3),
                SplitType.EQUAL,
                null);

        expenseService.addExpense(expense1);
        balanceService.showBalances();

        // ================= EXACT SPLIT =================
        System.out.println("\n=== Adding Exact Split Expense ===");

        Map<User, Double> exactSplit = new HashMap<>();
        exactSplit.put(u1, 300.0);
        exactSplit.put(u2, 200.0);
        exactSplit.put(u3, 100.0);

        Expense expense2 = new Expense(
                "E2",
                u2,
                600,
                Arrays.asList(u1, u2, u3),
                SplitType.EXACT,
                exactSplit);

        expenseService.addExpense(expense2);
        balanceService.showBalances();

        // ================= PERCENTAGE SPLIT =================
        System.out.println("\n=== Adding Percentage Split Expense ===");

        Map<User, Double> percentSplit = new HashMap<>();
        percentSplit.put(u1, 50.0);
        percentSplit.put(u2, 30.0);
        percentSplit.put(u3, 20.0);

        Expense expense3 = new Expense(
                "E3",
                u3,
                1000,
                Arrays.asList(u1, u2, u3),
                SplitType.PERCENTAGE,
                percentSplit);

        expenseService.addExpense(expense3);
        balanceService.showBalances();

        // ================= SIMPLIFY BALANCES =================
        System.out.println("\n=== Simplified Balances ===");
        balanceService.simplifyBalances();
        balanceService.showBalances();
    }
}
