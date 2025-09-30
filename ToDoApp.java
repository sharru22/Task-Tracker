

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class ToDoApp extends JFrame {
    private JTextField taskInput;
    private JButton addButton;
    private JPanel taskListPanel;
    private JScrollPane scrollPane;
    private ArrayList<TaskPanel> tasks;

    public ToDoApp() {
        setTitle("To-Do List App");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tasks = new ArrayList<>();

        // Top panel: input field + add button
        JPanel topPanel = new JPanel(new BorderLayout());
        taskInput = new JTextField();
        addButton = new JButton("Add Task");

        topPanel.add(taskInput, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        // Task list panel
        taskListPanel = new JPanel();
        taskListPanel.setLayout(new BoxLayout(taskListPanel, BoxLayout.Y_AXIS));

        scrollPane = new JScrollPane(taskListPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Add button action
        addButton.addActionListener(e -> addTask());

        setVisible(true);
    }

    private void addTask() {
        String text = taskInput.getText().trim();
        if (!text.isEmpty()) {
            TaskPanel task = new TaskPanel(text, this);
            tasks.add(task);
            taskListPanel.add(task);
            taskInput.setText("");
            taskListPanel.revalidate();
            taskListPanel.repaint();
        }
    }

    public void removeTask(TaskPanel task) {
        tasks.remove(task);
        taskListPanel.remove(task);
        taskListPanel.revalidate();
        taskListPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ToDoApp());
    }
}
