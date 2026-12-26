from notifier import Notifier


class LoggingNotifier(Notifier):
    def __init__(self, next_notifier):
        self.next = next_notifier
        self.logs = []

    def send(self, to, msg):
        self.logs.append("START")
        try:
            self.next.send(to, msg)
        except Exception:
            self.logs.append("FAILED")
            raise
        self.logs.append("SUCCESS")
