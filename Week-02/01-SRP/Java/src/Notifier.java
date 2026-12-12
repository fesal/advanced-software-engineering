import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Notifier {
    public final List<String> messages = new ArrayList<>();

    public void send(Reservation r) {
        String price = String.format(Locale.ROOT, "%d,%02d €", r.cents / 100, r.cents % 100);
        messages.add(r.student + ", " + r.course + " u konfirmua për " + price);
    }
}
