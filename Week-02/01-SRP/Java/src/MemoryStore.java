import java.util.ArrayList;
import java.util.List;

public class MemoryStore {
    public final List<Reservation> rows = new ArrayList<>();

    public void save(Reservation r) {
        rows.add(r);
    }
}
