from time import perf_counter_ns
from notifier import Notifier


class TimingNotifier(Notifier):
    def __init__(self, next_notifier):
        self.next = next_notifier
        self.nanos = []

    def send(self, to, msg):
        start = perf_counter_ns()
        try:
            self.next.send(to, msg)
        finally:
            self.nanos.append(perf_counter_ns() - start)
