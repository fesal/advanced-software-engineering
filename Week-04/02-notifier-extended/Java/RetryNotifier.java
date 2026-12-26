public class RetryNotifier implements Notifier {
    private final Notifier next;
    private final int limit;

    public RetryNotifier(Notifier n) { this(n, 1); }
    public RetryNotifier(Notifier n, AppConfig c) { this(n, c.maxRetries); }
    private RetryNotifier(Notifier n, int count) {
        next = n;
        limit = count;
    }

    public void send(String to, String msg) {
        TemporaryFailure last = null;
        for (int attempt = 0; attempt <= limit; attempt++) {
            try {
                next.send(to, msg);
                return;
            } catch (TemporaryFailure e) {
                last = e;
            }
        }
        throw last;
    }
}
