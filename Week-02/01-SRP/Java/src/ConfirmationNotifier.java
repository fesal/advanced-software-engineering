import java.util.List;
import java.util.Locale;

public class ConfirmationNotifier {
    private final List<String> messages;

    public ConfirmationNotifier(List<String> messages) {
        this.messages = messages;
    }

    public void sendConfirmation(Student student, Course course, int totalCents) {
        String price = String.format(Locale.ROOT, "%d,%02d €", totalCents / 100, totalCents % 100);
        messages.add(student.name + ", " + course.title + " u konfirmua për " + price);
    }
}
