@FunctionalInterface
public interface Policy {
    int price(int fee);

    static Policy discount(int percent) {
        return fee -> (int) (fee * (100L - percent) / 100);
    }
}
