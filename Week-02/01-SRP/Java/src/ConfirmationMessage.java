public class ConfirmationMessage {
    public static String format(Reservation reservation) {
        int euros = reservation.cents / 100;
        int cents = reservation.cents % 100;

        String price = euros + ",";
        if (cents < 10) {
            price += "0";
        }
        price += cents + " €";

        return reservation.student + ", " + reservation.course + " u konfirmua për " + price;
    }
}
