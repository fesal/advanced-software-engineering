package lab;

import java.util.ArrayList;
import java.util.List;

import static lab.DIPPara.euros;

class EmailNotifier implements Notifier {
    final List<String> messages = new ArrayList<>();

    @Override
    public void send(Reservation reservation) {
        messages.add("Email për " + reservation.student() + ": "
            + reservation.course() + " u konfirmua për "
            + euros(reservation.cents()));
    }
}
