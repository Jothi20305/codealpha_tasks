package studenttracker.ui;

import studenttracker.service.GradeManager;
import javax.swing.*;
import java.awt.*;

public class StudentGradeTrackerGUI extends JFrame {
    private GradeManager manager;
    private DefaultListModel<String> listModel;
    private JList<String> studentList;
    private JLabel avgLabel, highLabel, lowLabel;

    public StudentGradeTrackerGUI() {
        manager = new GradeManager();
        listModel = new DefaultListModel<>();

        setTitle("🎓 Student Grade Tracker");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(230, 240, 255));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Title
        JLabel title = new JLabel("📘 Student Grade Tracker", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(25, 25, 112));
        mainPanel.add(title, BorderLayout.NORTH);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBackground(new Color(230, 240, 255));

        JTextField nameField = new JTextField();
        JTextField gradeField = new JTextField();
        JButton addButton = new JButton("Add Student");
        addButton.setBackground(new Color(60, 179, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));

        inputPanel.add(new JLabel("Student Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Grade:"));
        inputPanel.add(gradeField);

        JPanel inputContainer = new JPanel(new BorderLayout());
        inputContainer.setBackground(new Color(230, 240, 255));
        inputContainer.add(inputPanel, BorderLayout.CENTER);
        inputContainer.add(addButton, BorderLayout.SOUTH);

        // Student List
        studentList = new JList<>(listModel);
        studentList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(studentList);

        // Report Panel
        JPanel reportPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        reportPanel.setBackground(new Color(245, 250, 255));
        avgLabel = new JLabel("Average: 0");
        highLabel = new JLabel("Highest: 0");
        lowLabel = new JLabel("Lowest: 0");

        for (JLabel lbl : new JLabel[]{avgLabel, highLabel, lowLabel}) {
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
            lbl.setForeground(new Color(0, 70, 140));
            reportPanel.add(lbl);
        }

        mainPanel.add(inputContainer, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(reportPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Button Action
        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (name.isEmpty() || gradeText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter both name and grade!");
                return;
            }

            try {
                int grade = Integer.parseInt(gradeText);
                manager.addStudent(name, grade);
                listModel.addElement(name + " - " + grade);
                updateReport();

                nameField.setText("");
                gradeField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Grade must be a number!");
            }
        });
    }

    private void updateReport() {
        avgLabel.setText("Average: " + String.format("%.2f", manager.calculateAverage()));
        highLabel.setText("Highest: " + manager.getHighestGrade());
        lowLabel.setText("Lowest: " + manager.getLowestGrade());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGradeTrackerGUI().setVisible(true));
    }
}
