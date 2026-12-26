from notifier import Notifier
from temporary_failure import TemporaryFailure


class RetryNotifier(Notifier):
    def __init__(self, next_notifier, config=None):
        self.next = next_notifier
        self.limit = 1 if config is None else config.max_retries

    def send(self, to, msg):
        retries = 0
        while True:
            try:
                self.next.send(to, msg)
                return
            except TemporaryFailure:
                if retries >= self.limit:
                    raise
                retries += 1
