package lab;

interface ReservationStore {
    void save(Reservation reservation);
    int count();
}
