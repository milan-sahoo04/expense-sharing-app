package util;

import model.User;

import java.util.Map;

public class ValidationUtil {

    /**
     * Validates exact split:
     * Sum of exact amounts must equal total expense amount
     */
    public static void validateExactSplit(double totalAmount, Map<User, Double> splitDetails) {
        if (splitDetails == null || splitDetails.isEmpty()) {
            throw new IllegalArgumentException("Exact split details cannot be empty.");
        }

        double sum = 0.0;
        for (double amount : splitDetails.values()) {
            if (amount < 0) {
                throw new IllegalArgumentException("Split amount cannot be negative.");
            }
            sum += amount;
        }

        if (Double.compare(sum, totalAmount) != 0) {
            throw new IllegalArgumentException(
                    "Exact split amounts (" + sum + ") do not match total expense (" + totalAmount + ").");
        }
    }

    /**
     * Validates percentage split:
     * Sum of percentages must be exactly 100
     */
    public static void validatePercentageSplit(Map<User, Double> splitDetails) {
        if (splitDetails == null || splitDetails.isEmpty()) {
            throw new IllegalArgumentException("Percentage split details cannot be empty.");
        }

        double sum = 0.0;
        for (double percentage : splitDetails.values()) {
            if (percentage < 0) {
                throw new IllegalArgumentException("Percentage value cannot be negative.");
            }
            sum += percentage;
        }

        if (Double.compare(sum, 100.0) != 0) {
            throw new IllegalArgumentException(
                    "Percentage split must total 100%, but found " + sum + "%.");
        }
    }
}
