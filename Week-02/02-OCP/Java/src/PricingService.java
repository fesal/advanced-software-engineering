public class PricingService extends Pricing {
    public PricingService() {
        register("STANDARD", Policy.discount(0));
        register("STUDENT", Policy.discount(10));
        register("PROFESSOR", Policy.discount(20));
        register("ALUMNI", Policy.discount(15));
        register("STAFF", Policy.discount(25));
    }
}
