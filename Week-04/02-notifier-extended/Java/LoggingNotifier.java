import java.util.ArrayList;
import java.util.List;

public class LoggingNotifier implements Notifier {
    private final Notifier next;
    public final List<String> logs = new ArrayList<>();

    public LoggingNotifier(Notifier n) { next = n; }

    public void send(String to, String msg) {
        logs.add("START");
        try {
            next.send(to, msg);
            logs.add("SUCCESS");
        } catch (RuntimeException failure) {
            logs.add("FAILED");
            throw failure;
        }
    }
}
