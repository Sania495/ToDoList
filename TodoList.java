package todoList;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TodoList extends JFrame {
    private JPanel taskPanel;
    private JTextField taskInputField;
    private JButton addButton, deleteButton;
    private int taskCounter = 1;
    private java.util.List<JCheckBox> taskList = new ArrayList<>();

    public TodoList() {
        // Frame setup
        setTitle("To-Do List with Checkboxes");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Input panel (top)
        JPanel inputPanel = new JPanel();
        taskInputField = new JTextField(20);
        addButton = new JButton("Add Task");
        inputPanel.add(taskInputField);
        inputPanel.add(addButton);

        // Task panel (center)
        taskPanel = new JPanel();
        taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(taskPanel);

        // Delete panel (bottom)
        JPanel deletePanel = new JPanel();
        deleteButton = new JButton("Delete Selected");
        deletePanel.add(deleteButton);

        // Add sub-panels to main panel
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(deletePanel, BorderLayout.SOUTH);

        // Add main panel to frame
        add(mainPanel);

        // Add task button logic
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String taskText = taskInputField.getText().trim();
                if (!taskText.isEmpty()) {
                    String numberedTask = taskCounter + ". " + taskText;
                    JCheckBox checkBox = new JCheckBox(numberedTask);
                    taskList.add(checkBox);
                    taskPanel.add(checkBox);
                    taskPanel.revalidate();
                    taskPanel.repaint();
                    taskInputField.setText("");
                    taskCounter++;
                }
            }
        });

        // Delete selected tasks logic
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ArrayList<JCheckBox> toRemove = new ArrayList<>();
                for (JCheckBox cb : taskList) {
                    if (cb.isSelected()) {
                        taskPanel.remove(cb);
                        toRemove.add(cb);
                    }
                }
                taskList.removeAll(toRemove);
                taskPanel.revalidate();
                taskPanel.repaint();
                renumberTasks(); // Reset numbering after deletion
            }
        });

        setVisible(true);
    }

    // Renumber tasks after deletions
    private void renumberTasks() {
        int number = 1;
        for (JCheckBox cb : taskList) {
            String text = cb.getText();
            int dotIndex = text.indexOf('.');
            if (dotIndex != -1) {
                String taskName = text.substring(dotIndex + 2); // after number and ". "
                cb.setText(number + ". " + taskName);
                number++;
            }
        }
        taskCounter = number;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TodoList());
    }
}


