public class RetryNotifier implements Notifier {
    private final Notifier next;

    public RetryNotifier(Notifier next) { this.next = next; }

    @Override
    public void send(String to, String msg) {
        for (int attempt = 0; ; attempt++) {
            try {
                next.send(to, msg);
                return;
            } catch (TemporaryFailure failure) {
                if (attempt == 1) {
                    throw failure;
                }
            }
        }
    }
}
