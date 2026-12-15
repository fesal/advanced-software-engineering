public class PercentageDiscountPolicy implements PricingPolicy {
    private final int discountPercent;

    public PercentageDiscountPolicy(int discountPercent) {
        this.discountPercent = discountPercent;
    }

    @Override
    public int apply(int fee) {
        if (fee <= 0) return 0;
        return (int) (fee * (100L - discountPercent) / 100);
    }
}
