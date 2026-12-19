class SeatInventory:
    # kontrollon a ka vend te lire ne kurs dhe e zen vendin

    def available(self, course):
        return course.seats > 0

    def take(self, course):
        course.seats -= 1
