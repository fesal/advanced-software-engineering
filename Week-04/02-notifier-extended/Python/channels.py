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
        email_sent = r.mail and self.config.email_enabled and self.attempt(
            self.email, r.email, r.course
        )
        sms_sent = r.sms and self.config.sms_enabled and self.attempt(
            self.sms, r.phone, r.course
        )
        sent = int(email_sent) + int(sms_sent)
        requested = int(r.mail) + int(r.sms)
        if sent == 0:
            return "SAVED_UNSENT"
        if sent == requested:
            return "CONFIRMED"
        return "PARTIAL"
