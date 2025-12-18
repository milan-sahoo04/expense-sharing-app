package strategy;

import model.User;
import java.util.List;
import java.util.Map;

public interface SplitStrategy {

    /*
     * Returns how much each user owes
     */
    Map<User, Double> calculateSplits(
            double totalAmount,
            List<User> participants,
            Map<User, Double> splitDetails);
}
