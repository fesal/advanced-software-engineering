import java.util.HashMap;
import java.util.Map;

public class PricingService {
    private final Map<String, PricingPolicy> policies = new HashMap<>();
    private final PricingPolicy defaultPolicy = new PercentageDiscountPolicy(0);

    public PricingService() {
        register("STANDARD", new PercentageDiscountPolicy(0));
        register("STUDENT", new PercentageDiscountPolicy(10));
        register("PROFESSOR", new PercentageDiscountPolicy(20));
        register("ALUMNI", new PercentageDiscountPolicy(15));
        register("STAFF", new PercentageDiscountPolicy(25));
    }

    public void register(String plan, PricingPolicy policy) {
        policies.put(plan, policy);
    }

    public int price(String plan, int fee) {
        return policies.getOrDefault(plan, defaultPolicy).apply(fee);
    }
}
