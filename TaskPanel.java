

import java.awt.*;
import javax.swing.*;

public class TaskPanel extends JPanel {
    private JLabel taskLabel;
    private JButton deleteButton;
    private ToDoApp app;

    public TaskPanel(String taskText, ToDoApp app) {
        this.app = app;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        taskLabel = new JLabel(taskText);
        deleteButton = new JButton("Delete");

        add(taskLabel, BorderLayout.CENTER);
        add(deleteButton, BorderLayout.EAST);

        // Delete action
        deleteButton.addActionListener(e -> app.removeTask(this));
    }
}
