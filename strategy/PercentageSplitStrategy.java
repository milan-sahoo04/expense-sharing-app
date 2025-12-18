package strategy;

import model.User;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PercentageSplitStrategy implements SplitStrategy {

    @Override
    public Map<User, Double> calculateSplits(
            double totalAmount,
            List<User> participants,
            Map<User, Double> splitDetails) {
        Map<User, Double> splits = new HashMap<>();

        for (User user : participants) {
            double percentage = splitDetails.get(user);
            double amount = (percentage / 100.0) * totalAmount;
            splits.put(user, amount);
        }
        return splits;
    }
}
