class InMemoryReservationStore:
    # rezervimet ruhen ne memorie (ne liste), pa databaze

    def __init__(self):
        self.rows = []

    def save(self, reservation):
        self.rows.append(reservation)
