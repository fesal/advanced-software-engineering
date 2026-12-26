package lab;

import java.util.*;

// nuk dergon email te vertete, vetem e regjistron
class EmailNotifier implements Notifier {
    final List<String> emails = new ArrayList<>();

    @Override
    public void send(Reservation r) {
        emails.add("Email: " + r.student() + ", " + r.course());
    }
}
