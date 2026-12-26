package lab;

import java.util.*;
import static lab.DIPPara.euros;

class Email implements Notifier {
    final List<String> messages = new ArrayList<>();

    public void send(Reservation r) {
        messages.add("Email për " + r.student() + ": " + r.course()
            + " u konfirmua për " + euros(r.cents()));
    }
}
