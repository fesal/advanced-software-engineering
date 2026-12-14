public class DiscountPlan implements PricingPlan {
    private final int discount;

    public DiscountPlan(int discount) {
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this.discount = discount;
    }

    @Override
    public int calculate(int fee) {
        long percentToPay = 100 - discount;
        long finalPrice = fee * percentToPay / 100;
        return (int) finalPrice;
    }
}
