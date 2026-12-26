package lab;

import java.util.*;

class MemoryStore implements ReservationStore {
    final List<Reservation> rows = new ArrayList<>();

    public void save(Reservation r) {
        rows.add(r);
    }

    public int count() { return rows.size(); }
}
