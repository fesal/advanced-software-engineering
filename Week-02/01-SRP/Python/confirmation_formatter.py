class ConfirmationFormatter:
    """Ndërton tekstin e konfirmimit. Ndryshon kur Sekretaria ndryshon tekstin."""

    def format(self, student, course, total):
        price = f"{total // 100},{total % 100:02d} €"
        return f"{student.name}, {course.title} u konfirmua për {price}"
