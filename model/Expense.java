package model;

import util.SplitType;
import java.util.List;
import java.util.Map;

public class Expense {

    private final String id;
    private final User paidBy;
    private final double amount;
    private final List<User> participants;
    private final SplitType splitType;

    /*
     * splitDetails meaning:
     * - EQUAL -> can be empty or null
     * - EXACT -> User -> exact amount
     * - PERCENTAGE -> User -> percentage
     */
    private final Map<User, Double> splitDetails;

    public Expense(
            String id,
            User paidBy,
            double amount,
            List<User> participants,
            SplitType splitType,
            Map<User, Double> splitDetails) {
        this.id = id;
        this.paidBy = paidBy;
        this.amount = amount;
        this.participants = participants;
        this.splitType = splitType;
        this.splitDetails = splitDetails;
    }

    public String getId() {
        return id;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public List<User> getParticipants() {
        return participants;
    }

    public SplitType getSplitType() {
        return splitType;
    }

    public Map<User, Double> getSplitDetails() {
        return splitDetails;
    }
}
