public class Channels {
    private final Notifier email, sms;
    private final AppConfig config;

    public Channels(Notifier e, Notifier s, AppConfig c) {
        email = e;
        sms = s;
        config = c;
    }

    private boolean attempt(Notifier n, String to, String msg) {
        try {
            n.send(to, msg);
            return true;
        } catch (TemporaryFailure e) {
            return false;
        }
    }

    public String send(Reservation r) {
        int requested = 0;
        int delivered = 0;

        if (r.mail) {
            requested++;
            if (config.emailEnabled && attempt(email, r.email, r.course)) {
                delivered++;
            }
        }
        if (r.sms) {
            requested++;
            if (config.smsEnabled && attempt(sms, r.phone, r.course)) {
                delivered++;
            }
        }

        if (delivered == 0) return "SAVED_UNSENT";
        return delivered == requested ? "CONFIRMED" : "PARTIAL";
    }
}
