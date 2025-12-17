import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CitizenReport extends JFrame {

    private CitizenDAO citizenDAO;

    public CitizenReport() {
        setTitle("Citizen Management Report");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        citizenDAO = new CitizenDAO();
        initComponents();
    }

    private void initComponents() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("Citizen Management Report", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(lblTitle, BorderLayout.NORTH);

        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        int total = citizenDAO.getTotalCitizens();

        int alive = citizenDAO.getAliveCitizens();
        int aliveMale = citizenDAO.getAliveMaleCitizens();
        int aliveFemale = citizenDAO.getAliveFemaleCitizens();

        int deceased = citizenDAO.getDeceasedCitizens();
        int deceasedMale = citizenDAO.getDeceasedMaleCitizens();
        int deceasedFemale = citizenDAO.getDeceasedFemaleCitizens();

        StringBuilder report = new StringBuilder();

        report.append("Total Citizens      : ").append(total).append("\n\n");

        report.append("ALIVE CITIZENS\n");
        report.append("-----------------\n");
        report.append("Total Alive         : ").append(alive).append("\n");
        report.append("Male (Alive)        : ").append(aliveMale).append("\n");
        report.append("Female (Alive)      : ").append(aliveFemale).append("\n\n");

        report.append("DECEASED CITIZENS\n");
        report.append("-----------------\n");
        report.append("Total Deceased      : ").append(deceased).append("\n");
        report.append("Male (Deceased)     : ").append(deceasedMale).append("\n");
        report.append("Female (Deceased)   : ").append(deceasedFemale).append("\n");

        reportArea.setText(report.toString());

        panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);

        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnClose);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
    }
}