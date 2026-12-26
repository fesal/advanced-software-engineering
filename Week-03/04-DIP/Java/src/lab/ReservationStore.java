package lab;

// cka i duhet sherbimit per ruajtjen, pa e ditur a eshte liste apo databaze
interface ReservationStore {
    void save(Reservation r);
    int count();
}
