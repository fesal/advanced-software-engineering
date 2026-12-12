public class PricingService {
    public int price(String plan, int fee) {
        return "STUDENT".equals(plan) ? (int) (fee * 90L / 100) : fee;
    }
}
