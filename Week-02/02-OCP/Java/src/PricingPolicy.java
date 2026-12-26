@FunctionalInterface
public interface PricingPolicy {
    int price(int fee);
}
