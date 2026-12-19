package lab;

class DeclinedPayment implements PaymentPort {
    int attemptedAmount;

    public boolean charge(int cents) {
        attemptedAmount = cents;
        return false;
    }
}
