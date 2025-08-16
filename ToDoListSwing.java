import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

public class ToDoListSwing extends JFrame {
    private DefaultTableModel tableModel;
    private int taskCounter = 0;

    public ToDoListSwing() {
        setTitle("To-Do List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(800, 500);
        setLocationRelativeTo(null);

        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.black); 
        add(mainPanel);

       
        JLabel headerLabel = new JLabel("To-Do List", JLabel.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        headerLabel.setBackground(new Color(255, 128, 0));
        headerLabel.setForeground(Color.WHITE); 
        headerLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(headerLabel, BorderLayout.NORTH);

        
        String[] columnNames = {"S.No", "Task", "Details", "Date-Time", "Remove"};
        tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = createTaskTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.getViewport().setBackground(Color.WHITE);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JButton addTaskButton = new JButton("+ Add Task +");
        addTaskButton.setFont(new Font("Arial", Font.BOLD, 16)); 
        addTaskButton.setBackground(new Color(255, 128, 0)); 
        addTaskButton.setForeground(Color.BLACK);
        addTaskButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2), 
            BorderFactory.createEmptyBorder(10, 20, 10, 20) 
        ));
        addTaskButton.setFocusPainted(false);
        addTaskButton.setPreferredSize(new Dimension(150, 40)); 
        addTaskButton.addActionListener(e -> showTaskDialog());

        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.add(addTaskButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private JTable createTaskTable() {
        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14)); 

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 16));
        header.setBackground(new Color(255, 128, 0)); 
        header.setForeground(Color.BLACK);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240)); 
                } else {
                    c.setBackground(new Color(200, 220, 255)); 
                }
                return c;
            }
        });

        table.setGridColor(new Color(200, 200, 200)); 
        table.getColumnModel().getColumn(4).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(4).setCellEditor(new ButtonEditor(tableModel, table));

        return table;
    }

    private void showTaskDialog() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setPreferredSize(new Dimension(400, 200));
        panel.setBackground(new Color(255, 128, 0)); 
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 4), 
            BorderFactory.createEmptyBorder(10, 20, 10, 20) 
        ));
    
        JTextField taskField = new JTextField();
        JTextField detailsField = new JTextField();
    
        JLabel taskLabel = new JLabel("Task:");
        JLabel detailsLabel = new JLabel("Details:");
    
        taskLabel.setForeground(Color.BLACK);
        detailsLabel.setForeground(Color.BLACK);
        taskField.setBackground(Color.WHITE);
        taskField.setForeground(Color.BLACK);
        detailsField.setBackground(Color.WHITE);
        detailsField.setForeground(Color.BLACK);
    
        panel.add(taskLabel);
        panel.add(taskField);
        panel.add(detailsLabel);
        panel.add(detailsField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Add Task", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            addTask(taskField.getText(), detailsField.getText());
        }
    }
    private void addTask(String task, String details) {
        if (task.isEmpty() || details.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Both fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String dateAdded = new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(new Date());
        tableModel.addRow(new Object[]{++taskCounter, task, details, dateAdded, "Remove"});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ToDoListSwing().setVisible(true));
    }

    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setText("Remove");
            setOpaque(true);
            setBackground(Color.RED);
            setForeground(Color.WHITE);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        private final DefaultTableModel model;
        private final JTable table;

        public ButtonEditor(DefaultTableModel model, JTable table) {
            super(new JCheckBox());
            this.model = model;
            this.table = table;
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            JButton button = new JButton("Remove");
            button.setOpaque(true);
            button.setBackground(Color.RED);
            button.setForeground(Color.WHITE);
            button.addActionListener(e -> {
   
                int modelRow = table.convertRowIndexToModel(row);
                if (modelRow >= 0) {
                    model.removeRow(modelRow); 
                }
                fireEditingStopped(); 
            });
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return "Remove";
        }
    }
}
