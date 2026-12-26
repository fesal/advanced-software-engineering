import java.util.ArrayList;
import java.util.List;

public class MemoryStore {
    public final List<Reservation> rows = new ArrayList<>();

    public void save(Reservation reservation) {
        rows.add(reservation);
    }
}
