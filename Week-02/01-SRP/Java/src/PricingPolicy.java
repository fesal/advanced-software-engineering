public class PricingPolicy {
    public int priceFor(Student student, int fee) {
        return "STUDENT".equals(student.plan) ? (int) (fee * 90L / 100) : fee;
    }
}
