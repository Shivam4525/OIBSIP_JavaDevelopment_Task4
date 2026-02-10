package exammodel;

import javax.swing.SwingUtilities;

public class ExamMain {
    public static void main(String[] args) {

        User user = new User("student", "1234");

        SwingUtilities.invokeLater(() -> new ExamGUI(user));
    }
}
