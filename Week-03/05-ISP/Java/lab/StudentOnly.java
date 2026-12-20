package lab;

class StudentOnly implements Booking {
    public String reserve(Student student) {
        return "TEST";
    }
}
