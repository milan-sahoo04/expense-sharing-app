package strategy;

import model.User;
import java.util.Map;

public class ExactSplitStrategy implements SplitStrategy {

    @Override
    public Map<User, Double> calculateSplits(
            double totalAmount,
            java.util.List<User> participants,
            Map<User, Double> splitDetails) {
        return splitDetails;
    }
}
