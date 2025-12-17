import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Home extends JFrame {

    private String username;

    public Home(String username) {
        this.username = username;

        setTitle("Social Monitoring System - Dashboard");
        setSize(650, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // ===== TOP: Welcome =====
        JLabel lblWelcome = new JLabel("Welcome, " + username, JLabel.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lblWelcome, BorderLayout.NORTH);

        // ===== CENTER: Main Buttons =====
        JPanel centerPanel = new JPanel(new GridLayout(3, 2, 20, 20));

        JButton btnUsers = new JButton("Manage Users");
        JButton btnCitizens = new JButton("Manage Citizens");
        JButton btnNewborns = new JButton("Manage Newborns");
        JButton btnDeaths = new JButton("Manage Deaths");
        JButton btnCitizenReport = new JButton("Citizens Report");
        JButton btnLogout = new JButton("Logout");

        centerPanel.add(btnUsers);
        centerPanel.add(btnCitizens);
        centerPanel.add(btnNewborns);
        centerPanel.add(btnDeaths);
        centerPanel.add(btnCitizenReport);
        centerPanel.add(btnLogout);

        panel.add(centerPanel, BorderLayout.CENTER);

        // ===== BUTTON ACTIONS =====

        btnUsers.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new UserManagement().setVisible(true);
            }
        });

        btnCitizens.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CitizenManagement().setVisible(true);
            }
        });

        btnNewborns.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new NewBornManagement().setVisible(true);
            }
        });

        btnDeaths.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new DeathManagement().setVisible(true);
            }
        });

        // This opens the NEW report you designed (Alive vs Deceased)
        btnCitizenReport.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CitizenReport().setVisible(true);
            }
        });


        btnLogout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginForm().setVisible(true);
            }
        });

        add(panel);
    }

    // Test main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Home("TestUser").setVisible(true);
            }
        });
    }
}
