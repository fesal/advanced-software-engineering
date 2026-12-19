class NotificationService:

    def __init__(self):
        self.messages = []

    def create_message(self, student, course, total):
        price = f"{total // 100},{total % 100:02d} €"
        message = f"{student.name}, {course.title} u konfirmua për {price}"
        self.messages.append(message)
        return message