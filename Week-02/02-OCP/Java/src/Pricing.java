import java.util.HashMap;
import java.util.Map;

public class Pricing {
    private static final Policy NO_DISCOUNT = fee -> fee;

    private final Map<String, Policy> plans = new HashMap<>();

    public void register(String plan, Policy rule) {
        plans.put(plan, rule);
    }

    public int price(String plan, int fee) {
        return plans.getOrDefault(plan, NO_DISCOUNT).price(fee);
    }
}
