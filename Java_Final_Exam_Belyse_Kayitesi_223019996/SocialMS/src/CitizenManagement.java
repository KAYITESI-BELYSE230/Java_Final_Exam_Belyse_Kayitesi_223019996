import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class CitizenManagement extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private CitizenDAO citizenDAO;

    public CitizenManagement() {
        setTitle("Manage Citizens");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        citizenDAO = new CitizenDAO();
        initComponents();
        loadCitizens();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID","Full Name","Gender","DOB","Status"},0){
            public boolean isCellEditable(int row,int col){return false;}
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("Add Citizen");
        JButton btnEdit = new JButton("Edit Citizen");
        JButton btnDelete = new JButton("Delete Citizen");

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);

        panel.add(btnPanel, BorderLayout.SOUTH);

        // Actions
        btnAdd.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){ addCitizen(); }
        });
        btnEdit.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){ editCitizen(); }
        });
        btnDelete.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){ deleteCitizen(); }
        });

        add(panel);
    }

    private void loadCitizens(){
        tableModel.setRowCount(0);
        for(String[] row : citizenDAO.getAllCitizens()){
            tableModel.addRow(row);
        }
    }

    private void addCitizen(){
        JTextField nameField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField dobField = new JTextField(); // yyyy-MM-dd
        Object[] message = {"Full Name:", nameField, "Gender:", genderField, "Date of Birth (yyyy-MM-dd):", dobField};

        int option = JOptionPane.showConfirmDialog(this,message,"Add Citizen",JOptionPane.OK_CANCEL_OPTION);
        if(option==JOptionPane.OK_OPTION){
            String name=nameField.getText().trim();
            String gender=genderField.getText().trim();
            String dob=dobField.getText().trim();
            if(!name.isEmpty() && !gender.isEmpty() && !dob.isEmpty()){
                if(citizenDAO.addCitizen(name,gender,dob)){
                    JOptionPane.showMessageDialog(this,"Citizen added successfully!");
                    loadCitizens();
                }else{
                    JOptionPane.showMessageDialog(this,"Failed to add citizen.");
                }
            }
        }
    }

    private void editCitizen(){
        int selectedRow = table.getSelectedRow();
        if(selectedRow>=0){
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow,0).toString());
            String name = tableModel.getValueAt(selectedRow,1).toString();
            String gender = tableModel.getValueAt(selectedRow,2).toString();
            String dob = tableModel.getValueAt(selectedRow,3).toString();

            JTextField nameField = new JTextField(name);
            JTextField genderField = new JTextField(gender);
            JTextField dobField = new JTextField(dob);

            Object[] message={"Full Name:",nameField,"Gender:",genderField,"DOB (yyyy-MM-dd):",dobField};
            int option = JOptionPane.showConfirmDialog(this,message,"Edit Citizen",JOptionPane.OK_CANCEL_OPTION);
            if(option==JOptionPane.OK_OPTION){
                if(citizenDAO.updateCitizen(id,nameField.getText().trim(),genderField.getText().trim(),dobField.getText().trim())){
                    JOptionPane.showMessageDialog(this,"Citizen updated successfully!");
                    loadCitizens();
                }else{
                    JOptionPane.showMessageDialog(this,"Failed to update citizen.");
                }
            }
        }else{
            JOptionPane.showMessageDialog(this,"Select a citizen first.");
        }
    }

    private void deleteCitizen(){
        int selectedRow = table.getSelectedRow();
        if(selectedRow>=0){
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow,0).toString());
            int confirm = JOptionPane.showConfirmDialog(this,"Delete selected citizen?","Confirm",JOptionPane.YES_NO_OPTION);
            if(confirm==JOptionPane.YES_OPTION){
                if(citizenDAO.deleteCitizen(id)){
                    JOptionPane.showMessageDialog(this,"Citizen deleted!");
                    loadCitizens();
                }else{
                    JOptionPane.showMessageDialog(this,"Failed to delete citizen.");
                }
            }
        }else{
            JOptionPane.showMessageDialog(this,"Select a citizen first.");
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(new Runnable(){
            public void run(){ new CitizenManagement().setVisible(true);}
        });
    }
}
