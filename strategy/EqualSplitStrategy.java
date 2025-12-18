package strategy;

import model.User;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EqualSplitStrategy implements SplitStrategy {

    @Override
    public Map<User, Double> calculateSplits(
            double totalAmount,
            List<User> participants,
            Map<User, Double> splitDetails) {
        Map<User, Double> splits = new HashMap<>();
        double share = totalAmount / participants.size();

        for (User user : participants) {
            splits.put(user, share);
        }
        return splits;
    }
}
