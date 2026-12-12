class ConfirmationNotifier:
    def __init__(self):
        self.messages = []

    def confirm(self, student, course, cents):
        price = f"{cents // 100},{cents % 100:02d} €"
        self.messages.append(f"{student.name}, {course.title} u konfirmua për {price}")