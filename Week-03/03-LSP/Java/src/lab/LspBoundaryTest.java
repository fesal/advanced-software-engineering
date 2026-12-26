package lab;

public class LspBoundaryTest {
    public static void main(String[] args) {
        Card card = new Card();
        ReservationService service = new ReservationService(card);
        service.pricing.register("ZERO", cents -> 0);

        String result = service.reserve(new Student("Student3", "ZERO"));
        check(result.equals("DECLINED"), "Zero-cent payment must be declined");
        check(card.charges.isEmpty(), "No charge should be recorded");
        check(service.course.seats == 1, "A declined payment must keep the seat available");
        check(service.store.count() == 0, "No reservation should be stored");
        check(service.notifier.messages.isEmpty(), "No confirmation should be sent");

        System.out.println("Zero-cent payment declined without changing reservation state: OK");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
