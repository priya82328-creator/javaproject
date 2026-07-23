import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 * Small helper methods for building the same-looking buttons, labels and
 * headers everywhere, so the main class stays short and readable.
 */
public class UiHelper {

    public static JButton button(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.BTN);
        btn.setForeground(Theme.TEXT);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 18, 10, 18));
        return btn;
    }

    public static JPanel header(String title) {
        JPanel panel = new JPanel();
        panel.setBackground(Theme.HEADER);
        panel.setBorder(new EmptyBorder(16, 20, 16, 20));
        JLabel label = new JLabel(title);
        label.setFont(Theme.TITLE);
        label.setForeground(Theme.TEXT);
        panel.add(label);
        return panel;
    }

    public static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.LABEL);
        l.setForeground(Theme.TEXT);
        return l;
    }

    public static JTextField textField() {
        JTextField field = new JTextField(16);
        field.setFont(Theme.FIELD);
        field.setBorder(new CompoundBorder(new LineBorder(Theme.BORDER, 1, true), new EmptyBorder(5, 8, 5, 8)));
        return field;
    }

    public static JTextArea textArea(int rows) {
        JTextArea area = new JTextArea(rows, 16);
        area.setFont(Theme.FIELD);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new CompoundBorder(new LineBorder(Theme.BORDER, 1, true), new EmptyBorder(5, 8, 5, 8)));
        return area;
    }

    public static JPanel card() {
        JPanel card = new JPanel();
        card.setBackground(Theme.CARD);
        card.setBorder(new CompoundBorder(new LineBorder(Theme.BORDER, 1, true), new EmptyBorder(16, 16, 16, 16)));
        return card;
    }
}