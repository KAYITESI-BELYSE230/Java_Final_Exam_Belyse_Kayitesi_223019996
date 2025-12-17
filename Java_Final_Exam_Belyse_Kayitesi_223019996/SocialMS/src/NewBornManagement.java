import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class NewBornManagement extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private NewBornDAO newbornDAO;

    public NewBornManagement() {
        setTitle("Manage Newborns");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        newbornDAO = new NewBornDAO();
        initComponents();
        loadNewborns();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        tableModel = new DefaultTableModel(new Object[]{"ID","Full Name","Gender","DOB","Mother"},0){
            public boolean isCellEditable(int row,int col){return false;}
        };
        table = new JTable(tableModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("Add Newborn");
        JButton btnUpdate = new JButton("Update Newborn");
        JButton btnDelete = new JButton("Delete Newborn");
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        panel.add(btnPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){ addNewborn(); }
        });
        btnUpdate.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){ updateNewborn(); }
        });
        btnDelete.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){ deleteNewborn(); }
        });

        add(panel);
    }

    private void loadNewborns(){
        tableModel.setRowCount(0);
        for(String[] row : newbornDAO.getAllNewborns()) tableModel.addRow(row);
    }

    private void addNewborn(){
        JTextField nameField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField dobField = new JTextField();
        JTextField motherField = new JTextField();
        Object[] message={"Full Name:",nameField,"Gender:",genderField,"DOB (yyyy-MM-dd):",dobField,"Mother Name:",motherField};
        int option = JOptionPane.showConfirmDialog(this,message,"Add Newborn",JOptionPane.OK_CANCEL_OPTION);
        if(option==JOptionPane.OK_OPTION){
            if(newbornDAO.addNewborn(nameField.getText().trim(),genderField.getText().trim(),dobField.getText().trim(),motherField.getText().trim())){
                JOptionPane.showMessageDialog(this,"Newborn added successfully!");
                loadNewborns();
            }else JOptionPane.showMessageDialog(this,"Failed to add newborn.");
        }
    }
    private void updateNewborn(){
        int selectedRow = table.getSelectedRow();
        if(selectedRow>=0){
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow,0).toString());
            String name = tableModel.getValueAt(selectedRow,1).toString();
            String gender = tableModel.getValueAt(selectedRow,2).toString();
            String dob = tableModel.getValueAt(selectedRow,3).toString();
            String mothername = tableModel.getValueAt(selectedRow,4).toString();

            JTextField nameField = new JTextField(name);
            JTextField genderField = new JTextField(gender);
            JTextField dobField = new JTextField(dob);
            JTextField motherField = new JTextField(mothername);

            Object[] message = {"Full Name:", nameField,"Gender:", genderField,"DOB (yyyy-MM-dd):", dobField,"Mother Name:", motherField};
            int option = JOptionPane.showConfirmDialog(this,message,"Edit Newborn",JOptionPane.OK_CANCEL_OPTION);
            if(option==JOptionPane.OK_OPTION){
            	if(newbornDAO.updateNewborn(id,nameField.getText().trim(),genderField.getText().trim(),dobField.getText().trim(),motherField.getText().trim()
            	)){
            	    JOptionPane.showMessageDialog(this,"Newborn updated successfully!");
            	    loadNewborns();
            	}else{
            	    JOptionPane.showMessageDialog(this,"Failed to update newborn.");
            	}

            }
        }else{
            JOptionPane.showMessageDialog(this,"Select a citizen first.");
        }
    }

    private void deleteNewborn(){
        int row = table.getSelectedRow();
        if(row>=0){
            int id=Integer.parseInt(tableModel.getValueAt(row,0).toString());
            if(newbornDAO.deleteNewborn(id)){
                JOptionPane.showMessageDialog(this,"Deleted successfully!");
                loadNewborns();
            }else JOptionPane.showMessageDialog(this,"Failed to delete.");
        }else JOptionPane.showMessageDialog(this,"Select a newborn first.");
    }
}
