import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class StudentManagementSystem extends JFrame implements ActionListener {
    private JTextField nameField, rollField, marksField;
    private JTextArea displayArea;
    private JButton addButton, viewButton, deleteButton, clearButton;
    private final String FILE_NAME = "students.txt";

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Roll No:"));
        rollField = new JTextField();
        inputPanel.add(rollField);

        inputPanel.add(new JLabel("Marks:"));
        marksField = new JTextField();
        inputPanel.add(marksField);

        addButton = new JButton("Add Student");
        addButton.addActionListener(this);
        inputPanel.add(addButton);

        clearButton = new JButton("Clear Fields");
        clearButton.addActionListener(this);
        inputPanel.add(clearButton);

        add(inputPanel, BorderLayout.NORTH);

        // Center Panel
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Bottom Panel
        JPanel buttonPanel = new JPanel();
        viewButton = new JButton("View Students");
        deleteButton = new JButton("Delete Student");
        viewButton.addActionListener(this);
        deleteButton.addActionListener(this);
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.equals("Add Student")) {
            addStudent();
        } else if (command.equals("View Students")) {
            viewStudents();
        } else if (command.equals("Delete Student")) {
            deleteStudent();
        } else if (command.equals("Clear Fields")) {
            nameField.setText("");
            rollField.setText("");
            marksField.setText("");
        }
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String roll = rollField.getText().trim();
        String marks = marksField.getText().trim();

        if (name.isEmpty() || roll.isEmpty() || marks.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(roll + "," + name + "," + marks);
            bw.newLine();
            JOptionPane.showMessageDialog(this, "Student Added Successfully!");
            nameField.setText("");
            rollField.setText("");
            marksField.setText("");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data!");
        }
    }

    private void viewStudents() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            displayArea.setText("Roll\tName\tMarks\n---------------------------\n");
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                displayArea.append(parts[0] + "\t" + parts[1] + "\t" + parts[2] + "\n");
            }
        } catch (IOException ex) {
            displayArea.setText("No records found!");
        }
    }

    private void deleteStudent() {
        String rollToDelete = JOptionPane.showInputDialog("Enter Roll No to delete:");
        if (rollToDelete == null || rollToDelete.trim().isEmpty()) return;

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (!parts[0].equals(rollToDelete)) {
                    bw.write(line);
                    bw.newLine();
                } else {
                    found = true;
                }
            }

            if (found) {
                JOptionPane.showMessageDialog(this, "Student Deleted!");
                inputFile.delete();
                tempFile.renameTo(inputFile);
            } else {
                JOptionPane.showMessageDialog(this, "Roll No not found!");
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error deleting student!");
        }
    }

    public static void main(String[] args) {
        new StudentManagementSystem();
    }
}
