import java.util.List;

public class ReservationRepository {
    private final List<Reservation> rows;

    public ReservationRepository(List<Reservation> rows) {
        this.rows = rows;
    }

    public void save(Reservation reservation) {
        rows.add(reservation);
    }
}
