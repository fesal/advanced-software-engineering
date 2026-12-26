import java.util.HashMap;
import java.util.Map;

public class PricingService {
    private final Map<String, PricingPolicy> plans = new HashMap<>();
    private final PricingPolicy fallback = fee -> fee;

    public PricingService() {
        register("STANDARD", fallback);
        register("STUDENT", fee -> (int) (fee * 90L / 100));
        register("PROFESSOR", fee -> (int) (fee * 80L / 100));
        register("ALUMNI", fee -> (int) (fee * 85L / 100));
        register("STAFF", fee -> (int) (fee * 75L / 100));
    }

    public void register(String plan, PricingPolicy policy) {
        plans.put(plan, policy);
    }

    public int price(String plan, int fee) {
        return plans.getOrDefault(plan, fallback).price(fee);
    }
}
