 import java.awt.*;
import javax.swing.*;

public class FancyTaskManager {
    private static DefaultListModel<String> taskModel = new DefaultListModel<>();

    public static void main(String[] args) {
        JFrame frame = new JFrame("🌈 Fancy Task Manager 🌈");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 🌟 Gradient background panel
        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0,
                        new Color(255, 182, 193), // pink
                        getWidth(), getHeight(),
                        new Color(173, 216, 230)); // light blue
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(15, 15));
        frame.setContentPane(background);

        // 🌟 Title
        JLabel title = new JLabel("✨ My Fancy Task Manager ✨", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(75, 0, 130));
        background.add(title, BorderLayout.NORTH);

        // 📝 Task input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setOpaque(false);
        inputPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JTextField taskInput = new JTextField(20);
        taskInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        taskInput.setBackground(new Color(255, 255, 224));
        taskInput.setBorder(BorderFactory.createLineBorder(new Color(128, 0, 128), 2));

        JButton addButton = new JButton("➕ Add Task");
        styleButton(addButton, new Color(144, 238, 144), new Color(0, 100, 0));

        JButton deleteButton = new JButton("❌ Delete Task");
        styleButton(deleteButton, new Color(255, 182, 193), new Color(139, 0, 0));

        inputPanel.add(taskInput);
        inputPanel.add(addButton);
        inputPanel.add(deleteButton);

        background.add(inputPanel, BorderLayout.SOUTH);

        // 📋 Task List with custom renderer
        JList<String> taskList = new JList<>(taskModel);
        taskList.setFont(new Font("Segoe UI", Font.BOLD, 16));
        taskList.setCellRenderer(new TaskRenderer());

        // 🌀 Centered scroll panel
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 128), 3));
        background.add(scrollPane, BorderLayout.CENTER);

        // ✅ Preloaded fancy tasks
        taskModel.addElement("📌 Finish Homework ✍️");
        taskModel.addElement("📌 Buy Groceries 🛒");
        taskModel.addElement("📌 Call a Friend 📞");
        taskModel.addElement("📌 Workout 💪");
        taskModel.addElement("📌 Read a Book 📚");

        // ➕ Add action
        addButton.addActionListener(e -> {
            String task = taskInput.getText().trim();
            if (!task.isEmpty()) {
                taskModel.addElement("📌 " + task);
                taskInput.setText("");
            }
        });

        // ❌ Delete action
        deleteButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex != -1) {
                taskModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(frame, "⚠️ Please select a task to delete!");
            }
        });

        frame.setVisible(true);
    }

    // 🎨 Button styling
    private static void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createLineBorder(fg, 2));
        button.setPreferredSize(new Dimension(130, 35));
    }

    // 🎨 Custom Renderer for colorful tasks
    static class TaskRenderer extends DefaultListCellRenderer {
        public Component getListCellRendererComponent(JList<?> list, Object value,
                                                      int index, boolean isSelected,
                                                      boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            // Alternate row colors
            if (isSelected) {
                label.setBackground(new Color(255, 140, 0)); // Orange highlight
                label.setForeground(Color.WHITE);
            } else if (index % 2 == 0) {
                label.setBackground(new Color(224, 255, 255)); // Light cyan
                label.setForeground(new Color(25, 25, 112));
            } else {
                label.setBackground(new Color(255, 228, 225)); // Misty rose
                label.setForeground(new Color(75, 0, 130));
            }

            label.setOpaque(true);
            label.setFont(new Font("Segoe UI", Font.BOLD, 16));
            return label;
        }
    }
}