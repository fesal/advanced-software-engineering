public final class Reservation {
    public final String student, course, email, phone;
    public final boolean mail, sms, priority;

    private Reservation(Builder b) {
        student = b.student.trim();
        course = b.course.trim();
        email = b.email;
        phone = b.phone;
        mail = b.mail;
        sms = b.sms;
        priority = b.priority;
    }

    public static class Builder {
        private final String student, course;
        private String email, phone;
        private boolean mail, sms, priority;

        public Builder(String s, String c) { student = s; course = c; }
        public Builder email(String v) { email = v; return this; }
        public Builder phone(String v) { phone = v; return this; }
        public Builder smsEnabled(boolean v) { sms = v; return this; }
        public Builder emailEnabled(boolean v) { mail = v; return this; }
        public Builder priority(boolean v) { priority = v; return this; }
        private boolean blank(String s) { return s == null || s.isBlank(); }

        public Reservation build() {
            if (blank(student) || blank(course)) {
                throw new IllegalArgumentException("Student and course are required");
            }
            if (!mail && !sms) {
                throw new IllegalArgumentException("At least one notification channel is required");
            }
            if (mail && blank(email)) {
                throw new IllegalArgumentException("An email address is required");
            }
            if (sms && blank(phone)) {
                throw new IllegalArgumentException("A phone number is required");
            }
            return new Reservation(this);
        }
    }
}
