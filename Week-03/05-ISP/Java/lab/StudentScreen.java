package lab;

class StudentScreen {
    private final Booking booking;
    private final Student student;

    StudentScreen(Booking booking, Student student) {
        this.booking = booking;
        this.student = student;
    }

    String reserve() {
        return booking.reserve(student);
    }
}
