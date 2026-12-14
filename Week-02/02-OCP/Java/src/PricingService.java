import java.util.HashMap;
import java.util.Map;

public class PricingService {
    private final Map<String, PricingPlan> plans = new HashMap<>();

    public PricingService() {
        register("STANDARD", new DiscountPlan(0));
        register("STUDENT", new DiscountPlan(10));
        register("PROFESSOR", new DiscountPlan(20));
        register("ALUMNI", new DiscountPlan(15));
        register("STAFF", new DiscountPlan(25));
    }

    public void register(String name, PricingPlan plan) {
        plans.put(name, plan);
    }

    public int price(String plan, int fee) {
        PricingPlan selected = plans.get(plan);
        if (selected == null) {
            return fee;
        }
        return selected.calculate(fee);
    }
}
