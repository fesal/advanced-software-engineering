import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SMSNotifier {
    public final List<String> messages = new ArrayList<>();

    public void confirm(Student student, Course course, int cents) {
        String price = String.format(Locale.ROOT, "%d,%02d €", cents / 100, cents % 100);
        messages.add(student.name + ", " + course.title + " u konfirmua për " + price);
    }
}
