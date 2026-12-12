import java.util.ArrayList;
import java.util.List;

public class PaymentGateway {
    public final List<Integer> charges = new ArrayList<>();

    public boolean charge(int cents) {
        charges.add(cents);
        return true;
    }
}
