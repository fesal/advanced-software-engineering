import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TimingLab {
    public static void main(String[] args) {
        List<Long> attempts = new ArrayList<>();
        List<Long> operations = new ArrayList<>();
        AppConfig config = AppConfig.getInstance();

        for (int i = 0; i < 20; i++) {
            TimingNotifier timer = new TimingNotifier(new EmailNotifier(1));
            RetryNotifier retry = new RetryNotifier(timer, config);
            retry.send("Student1", "Java Advanced");
            attempts.addAll(timer.nanos);

            RetryNotifier sender = new RetryNotifier(new EmailNotifier(1), config);
            TimingNotifier total = new TimingNotifier(sender);
            total.send("Student1", "Java Advanced");
            operations.addAll(total.nanos);
        }

        printMedian("Retry(Timing(Email))", attempts);
        printMedian("Timing(Retry(Email))", operations);
    }

    static void printMedian(String name, List<Long> times) {
        Collections.sort(times);
        int middle = times.size() / 2;
        double median = (times.get(middle - 1) + times.get(middle)) / 2.0;
        System.out.println(name + " - " + times.size() + " matje, mediana " + median + " ns");
    }
}
