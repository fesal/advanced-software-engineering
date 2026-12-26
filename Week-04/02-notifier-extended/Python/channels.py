from temporary_failure import TemporaryFailure


class Channels:
    def __init__(self, email, sms, config):
        self.email = email
        self.sms = sms
        self.config = config

    def attempt(self, notifier, to, msg):
        try:
            notifier.send(to, msg)
            return True
        except TemporaryFailure:
            return False

    def send(self, r):
        requested = 0
        sent = 0
        if r.mail:
            requested += 1
            if self.config.email_enabled and self.attempt(self.email, r.email, r.course):
                sent += 1
        if r.sms:
            requested += 1
            if self.config.sms_enabled and self.attempt(self.sms, r.phone, r.course):
                sent += 1
        if sent == 0:
            return "SAVED_UNSENT"
        return "CONFIRMED" if sent == requested else "PARTIAL"
