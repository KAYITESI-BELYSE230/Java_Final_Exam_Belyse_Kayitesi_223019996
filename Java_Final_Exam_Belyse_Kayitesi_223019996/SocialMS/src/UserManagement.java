import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class UserManagement extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private UserDAO userDAO;

    public UserManagement() {
        setTitle("User Management");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        userDAO = new UserDAO();

        initComponents();
        loadUsers();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Table
        tableModel = new DefaultTableModel(new Object[]{"Username", "Password"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false; // prevent direct editing
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("Add User");
        JButton btnEdit = new JButton("Edit Password");
        JButton btnDelete = new JButton("Delete User");

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        panel.add(btnPanel, BorderLayout.SOUTH);

        // Button actions
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addUser();
            }
        });

        btnEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editUser();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteUser();
            }
        });

        add(panel);
    }

    private void loadUsers() {
        tableModel.setRowCount(0); // clear existing
        for (String[] user : userDAO.getAllUsers()) {
            tableModel.addRow(user);
        }
    }

    private void addUser() {
        JTextField usernameField = new JTextField();
        JTextField passwordField = new JTextField();
        Object[] message = {"Username:", usernameField, "Password:", passwordField};

        int option = JOptionPane.showConfirmDialog(this, message, "Add User", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();
            if (!username.isEmpty() && !password.isEmpty()) {
                if (userDAO.createUser(username, password)) {
                    JOptionPane.showMessageDialog(this, "User added successfully!");
                    loadUsers();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add user.");
                }
            }
        }
    }

    private void editUser() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String username = (String) tableModel.getValueAt(selectedRow, 0);
            String newPassword = JOptionPane.showInputDialog(this, "Enter new password for " + username + ":");
            if (newPassword != null && !newPassword.trim().isEmpty()) {
                if (userDAO.updateUser(username, newPassword)) {
                    JOptionPane.showMessageDialog(this, "Password updated!");
                    loadUsers();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update password.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a user first.");
        }
    }

    private void deleteUser() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String username = (String) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Delete user " + username + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (userDAO.deleteUser(username)) {
                    JOptionPane.showMessageDialog(this, "User deleted!");
                    loadUsers();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete user.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a user first.");
        }
    }

    // Optional main method for testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new UserManagement().setVisible(true);
            }
        });
    }
}
