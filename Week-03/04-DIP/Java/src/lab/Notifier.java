package lab;

// cka i duhet sherbimit per njoftimin, pa e ditur a eshte SMS apo email
interface Notifier {
    void send(Reservation r);
}
