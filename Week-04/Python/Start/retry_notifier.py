from notifier import Notifier
from temporary_failure import TemporaryFailure


class RetryNotifier(Notifier):
    def __init__(self, next_notifier: Notifier):
        self.next = next_notifier

    def send(self, to: str, msg: str) -> None:
        try:
            self.next.send(to, msg) #Provo
        except TemporaryFailure:

            self.next.send(to, msg) #Provo edhe njeher
