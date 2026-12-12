public class SeatInventory {
    public boolean available(Course course) {
        return course.seats > 0;
    }

    public void take(Course course) {
        course.seats--;
    }
}
