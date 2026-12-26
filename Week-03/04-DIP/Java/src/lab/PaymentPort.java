package lab;

// Refuzimi është i lejueshëm edhe për një shumë pozitive.
@FunctionalInterface
interface PaymentPort {
    boolean charge(int cents);
}
