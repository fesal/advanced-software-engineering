from notifier import Notifier


class MetricsNotifier(Notifier):
    def __init__(self, next_notifier: Notifier):
        self.next = next_notifier
        self.calls = 0
        self.successes = 0

    def send(self, to: str, msg: str) -> None:
        self.calls += 1 #i numrojna thirrjet para se me dergu
        self.next.send(to, msg) #i dergojna
        self.successes +=1 #nese 2 deshtoi ateher 3 nuk ekzekutohet
        