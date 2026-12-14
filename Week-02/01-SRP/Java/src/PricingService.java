public class PricingService {
    public static int price(String plan, int fee) {
        if ("STUDENT".equals(plan)) {
            long fullPrice = fee;
            long studentPrice = fullPrice * 90 / 100;
            return (int) studentPrice;
        }
        return fee;
    }
}
