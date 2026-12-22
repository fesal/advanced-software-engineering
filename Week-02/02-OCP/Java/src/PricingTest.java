public class PricingTest {
    public static void main(String[] args) {
        PricingService pricing = new PricingService();
        verify(pricing, "STANDARD", 10000, 10000);
        verify(pricing, "STUDENT", 10000, 9000);
        verify(pricing, "PROFESSOR", 10000, 8000);
        verify(pricing, "ALUMNI", 10000, 8500);
        verify(pricing, "STAFF", 10000, 7500);
        verify(pricing, "STAFF", 12345, 9258);
        verify(pricing, "OTHER", 10000, 10000);
        verify(pricing, "STUDENT", 10001, 9000);

        pricing.register("VIP", new PercentageDiscountPolicy(30));
        verify(pricing, "VIP", 10000, 7000);
    }

    private static void verify(PricingService pricing, String plan, int fee, int expected) {
        int actual = pricing.price(plan, fee);
        if (actual != expected) {
            throw new AssertionError(plan + " expected " + expected + ", got " + actual);
        }
        System.out.println(plan + " (" + fee + ") = " + actual + " OK");
    }
}
