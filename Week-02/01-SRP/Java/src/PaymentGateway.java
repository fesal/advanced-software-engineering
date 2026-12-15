import java.util.List;

public class PaymentGateway {
    private final List<Integer> charges;

    public PaymentGateway(List<Integer> charges) {
        this.charges = charges;
    }

    public void charge(int amountCents) {
        charges.add(amountCents);
    }
}
