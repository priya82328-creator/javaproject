import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Patient Record System - main window.
 * Screens: Home -> New Patient Form / Old Patient List -> Patient Detail
 * (This class was called "PatientApp" before, now renamed to "patient")
 */
public class patient extends JFrame {

    private final CardLayout cards = new CardLayout();
    private final JPanel screens = new JPanel(cards);
    private final List<Main> patients = new ArrayList<>(Patientstorage.load());

    private JLabel countLabel;
    private JPanel oldListPanel;

    // form fields (created once, reused every time the form opens)
    private JTextField idField, nameField, ageField, phoneField, bloodField;
    private JTextArea addressField, diseaseField;
    private JComboBox<String> genderField;

    public patient() {
        setTitle("Patient Record System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(430, 620);
        setMinimumSize(new Dimension(400, 560));
        setLocationRelativeTo(null);
        getContentPane().setBackground(Theme.BG);

        screens.add(buildHomeScreen(), "HOME");
        screens.add(buildFormScreen(), "FORM");
        screens.add(buildListScreen(), "LIST");

        add(screens);
        cards.show(screens, "HOME");
    }

    // ---------- HOME ----------
    private JPanel buildHomeScreen() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Theme.BG);
        panel.add(UiHelper.header("🏥 Patient Records"), BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Theme.BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 0, 12, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JButton newBtn = UiHelper.button("➕  New Patient", Theme.PRIMARY);
        JButton oldBtn = UiHelper.button("📋  Old Patients", Theme.SECONDARY);
        newBtn.setPreferredSize(new Dimension(220, 50));
        oldBtn.setPreferredSize(new Dimension(220, 50));

        newBtn.addActionListener(e -> {
            clearForm();
            cards.show(screens, "FORM");
        });
        oldBtn.addActionListener(e -> {
            if (checkPassword()) {
                refreshList();
                cards.show(screens, "LIST");
            }
        });

        gbc.gridy = 0; center.add(newBtn, gbc);
        gbc.gridy = 1; center.add(oldBtn, gbc);
        panel.add(center, BorderLayout.CENTER);

        countLabel = new JLabel("Saved records: " + patients.size(), SwingConstants.CENTER);
        countLabel.setFont(Theme.FIELD);
        countLabel.setForeground(Theme.TEXT);
        countLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        panel.add(countLabel, BorderLayout.SOUTH);

        return panel;
    }

    // ---------- PASSWORD CHECK ----------
    private boolean checkPassword() {
        JPasswordField passwordField = new JPasswordField();
        int result = JOptionPane.showConfirmDialog(this, passwordField,
                "Enter password to view patient records", JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) return false;

        String entered = new String(passwordField.getPassword());
        if (PasswordUtil.isCorrect(entered)) {
            return true;
        } else {
            JOptionPane.showMessageDialog(this, "Incorrect password.", "Access Denied", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    // ---------- NEW PATIENT FORM ----------
    private JPanel buildFormScreen() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Theme.BG);
        panel.add(UiHelper.header("➕ New Patient"), BorderLayout.NORTH);

        JPanel card = UiHelper.card();
        card.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        idField = UiHelper.textField();
        idField.setEditable(false);
        nameField = UiHelper.textField();
        ageField = UiHelper.textField();
        phoneField = UiHelper.textField();
        bloodField = UiHelper.textField();
        genderField = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        genderField.setFont(Theme.FIELD);
        addressField = UiHelper.textArea(2);
        diseaseField = UiHelper.textArea(2);

        int row = 0;
        addRow(card, gbc, row++, "ID", idField);
        addRow(card, gbc, row++, "Name", nameField);
        addRow(card, gbc, row++, "Age", ageField);
        addRow(card, gbc, row++, "Gender", genderField);
        addRow(card, gbc, row++, "Phone", phoneField);
        addRow(card, gbc, row++, "Blood Group", bloodField);
        addRow(card, gbc, row++, "Address", new JScrollPane(addressField));
        addRow(card, gbc, row++, "Disease", new JScrollPane(diseaseField));

        JScrollPane scroll = new JScrollPane(card);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(14);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottom.setBackground(Theme.BG);
        JButton saveBtn = UiHelper.button("💾 Save", Theme.PRIMARY);
        JButton backBtn = UiHelper.button("⬅ Back", Theme.WARN);
        saveBtn.addActionListener(e -> saveNewPatient());
        backBtn.addActionListener(e -> cards.show(screens, "HOME"));
        bottom.add(saveBtn);
        bottom.add(backBtn);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private void addRow(JPanel card, GridBagConstraints gbc, int row, String labelText, JComponent field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0;
        card.add(UiHelper.label(labelText), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        card.add(field, gbc);
    }

    private void clearForm() {
        idField.setText(nextId());
        nameField.setText("");
        ageField.setText("");
        phoneField.setText("");
        bloodField.setText("");
        addressField.setText("");
        diseaseField.setText("");
        genderField.setSelectedIndex(0);
    }

    private String nextId() {
        return String.format("P%03d", patients.size() + 1);
    }

    private void saveNewPatient() {
        String name = nameField.getText().trim();
        String age = ageField.getText().trim();

        if (name.isEmpty() || !age.matches("\\d{1,3}")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid name and age.");
            return;
        }

        Main p = new Main(idField.getText(), name, age,
                (String) genderField.getSelectedItem(),
                phoneField.getText().trim(), bloodField.getText().trim(),
                addressField.getText().trim(), diseaseField.getText().trim());

        patients.add(p);
        Patientstorage.save(patients);
        countLabel.setText("Saved records: " + patients.size());

        JOptionPane.showMessageDialog(this, "Patient saved with ID " + p.id);
        cards.show(screens, "HOME");
    }

    // ---------- OLD PATIENT LIST ----------
    private JPanel buildListScreen() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Theme.BG);
        panel.add(UiHelper.header("📋 Old Patients"), BorderLayout.NORTH);

        oldListPanel = new JPanel();
        oldListPanel.setLayout(new BoxLayout(oldListPanel, BoxLayout.Y_AXIS));
        oldListPanel.setBackground(Theme.BG);
        oldListPanel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JScrollPane scroll = new JScrollPane(oldListPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(14);
        panel.add(scroll, BorderLayout.CENTER);

        JButton backBtn = UiHelper.button("⬅ Back", Theme.WARN);
        backBtn.addActionListener(e -> cards.show(screens, "HOME"));
        JPanel bottom = new JPanel();
        bottom.setBackground(Theme.BG);
        bottom.add(backBtn);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private void refreshList() {
        oldListPanel.removeAll();

        if (patients.isEmpty()) {
            oldListPanel.add(UiHelper.label("No patients saved yet."));
        } else {
            for (Main p : patients) {
                oldListPanel.add(buildPatientRow(p));
                oldListPanel.add(Box.createVerticalStrut(8));
            }
        }
        oldListPanel.revalidate();
        oldListPanel.repaint();
    }

    private JPanel buildPatientRow(Main p) {
        JPanel row = UiHelper.card();
        row.setLayout(new BorderLayout());
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        row.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel info = new JLabel(p.id + " - " + p.name + " (" + p.age + ", " + p.gender + ")");
        info.setFont(Theme.LABEL);
        info.setForeground(Theme.TEXT);
        row.add(info, BorderLayout.CENTER);

        row.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { showDetail(p); }
            public void mouseEntered(MouseEvent e) { row.setBackground(Theme.SECONDARY); }
            public void mouseExited(MouseEvent e) { row.setBackground(Theme.CARD); }
        });
        return row;
    }

    // ---------- PATIENT DETAIL ----------
    private void showDetail(Main p) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Theme.BG);
        panel.add(UiHelper.header("🩺 " + p.name), BorderLayout.NORTH);

        JPanel card = UiHelper.card();
        card.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;
        row = detailRow(card, gbc, row, "ID", p.id);
        row = detailRow(card, gbc, row, "Name", p.name);
        row = detailRow(card, gbc, row, "Age", p.age);
        row = detailRow(card, gbc, row, "Gender", p.gender);
        row = detailRow(card, gbc, row, "Phone", p.phone);
        row = detailRow(card, gbc, row, "Blood Group", p.blood);
        row = detailRow(card, gbc, row, "Address", p.address);
        row = detailRow(card, gbc, row, "Disease", p.disease);

        JScrollPane scroll = new JScrollPane(card);
        scroll.setBorder(null);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottom.setBackground(Theme.BG);

        JButton deleteBtn = UiHelper.button("🗑 Delete", Theme.WARN);
        deleteBtn.addActionListener(e -> {
            int ok = JOptionPane.showConfirmDialog(this, "Delete this record?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                patients.remove(p);
                Patientstorage.save(patients);
                countLabel.setText("Saved records: " + patients.size());
                screens.remove(panel);
                refreshList();
                cards.show(screens, "LIST");
            }
        });

        JButton backBtn = UiHelper.button("⬅ Back", Theme.SECONDARY);
        backBtn.addActionListener(e -> {
            screens.remove(panel);
            cards.show(screens, "LIST");
        });

        bottom.add(deleteBtn);
        bottom.add(backBtn);
        panel.add(bottom, BorderLayout.SOUTH);

        screens.add(panel, "DETAIL");
        cards.show(screens, "DETAIL");
    }

    private int detailRow(JPanel card, GridBagConstraints gbc, int row, String label, String value) {
        gbc.gridx = 0; gbc.gridy = row;
        card.add(UiHelper.label(label), gbc);
        gbc.gridx = 1;
        JLabel val = new JLabel(value == null || value.isEmpty() ? "-" : value);
        val.setFont(Theme.FIELD);
        val.setForeground(Theme.TEXT);
        card.add(val, gbc);
        return row + 1;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new patient().setVisible(true));
    }
}