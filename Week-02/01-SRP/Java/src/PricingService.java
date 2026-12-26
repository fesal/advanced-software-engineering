public class PricingService {
    public int price(Student student, int fee) {
        if ("STUDENT".equals(student.plan)) {
            return (int) (fee * 90L / 100);
        }
        return fee;
    }
}
