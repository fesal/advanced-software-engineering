class ConfirmationNotifier:
    # e krijon mesazhin e konfirmimit, nese sekretaria do tekst tjeter ndryshohet ketu

    def __init__(self):
        self.messages = []

    def send(self, reservation):
        total = reservation.cents
        price = f"{total // 100},{total % 100:02d} €"
        self.messages.append(f"{reservation.student}, {reservation.course} u konfirmua për {price}")
