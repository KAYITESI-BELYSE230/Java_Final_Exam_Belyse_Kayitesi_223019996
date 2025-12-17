import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class DeathManagement extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private DeathDAO deathDAO;
    private CitizenDAO citizenDAO;

    public DeathManagement() {
        setTitle("Manage Deaths");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        deathDAO = new DeathDAO();
        citizenDAO = new CitizenDAO();

        initComponents();
        loadDeaths();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10,10));

        tableModel = new DefaultTableModel(new Object[]{"ID","Citizen Name","Date of Death","Cause"},0){
            public boolean isCellEditable(int row,int col){return false;}
        };
        table = new JTable(tableModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("Add Death");
        JButton btnUpdate = new JButton("Update Death");
        JButton btnDelete = new JButton("Delete Death");
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        panel.add(btnPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(new ActionListener(){ public void actionPerformed(ActionEvent e){ addDeath(); }});
        btnUpdate.addActionListener(new ActionListener(){ public void actionPerformed(ActionEvent e){ updateDeath(); }});
        btnDelete.addActionListener(new ActionListener(){ public void actionPerformed(ActionEvent e){ deleteDeath(); }});

        add(panel);
    }

    private void loadDeaths(){
        tableModel.setRowCount(0);
        for(String[] row : deathDAO.getAllDeaths()) tableModel.addRow(row);
    }

    private void addDeath(){
        // Select citizen first
        java.util.List<String[]> citizens = citizenDAO.getAllCitizens();
        if(citizens.isEmpty()){
            JOptionPane.showMessageDialog(this,"No citizens found.");
            return;
        }
        String[] names = new String[citizens.size()];
        final int[] ids = new int[citizens.size()];
        for(int i=0;i<citizens.size();i++){
            ids[i]=Integer.parseInt(citizens.get(i)[0]);
            names[i] = citizens.get(i)[1];
        }
        JComboBox<String> citizenBox = new JComboBox<String>(names);
        JTextField dateField = new JTextField();
        JTextField causeField = new JTextField();
        Object[] message={"Select Citizen:",citizenBox,"Date of Death (yyyy-MM-dd):",dateField,"Cause:",causeField};
        int option = JOptionPane.showConfirmDialog(this,message,"Add Death",JOptionPane.OK_CANCEL_OPTION);
        if(option==JOptionPane.OK_OPTION){
            int selectedIndex = citizenBox.getSelectedIndex();
            if(deathDAO.addDeath(ids[selectedIndex],dateField.getText().trim(),causeField.getText().trim())){
                JOptionPane.showMessageDialog(this,"Death recorded and citizen marked deceased!");
                loadDeaths();
            }else JOptionPane.showMessageDialog(this,"Failed to record death.");
        }
    }

    private void updateDeath(){
        int selectedRow = table.getSelectedRow();
        if(selectedRow >= 0){
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow,0).toString());
            String dod = tableModel.getValueAt(selectedRow,2).toString();
            String cause = tableModel.getValueAt(selectedRow,3).toString();

            JTextField dodField = new JTextField(dod);
            JTextField causeField = new JTextField(cause);

            Object[] message = {"Date of Death (yyyy-MM-dd):", dodField, "Cause:", causeField};
            int option = JOptionPane.showConfirmDialog(this, message, "Edit Death", JOptionPane.OK_CANCEL_OPTION);

            if(option == JOptionPane.OK_OPTION){
                if(deathDAO.updateDeath(id, dodField.getText().trim(), causeField.getText().trim())){
                    JOptionPane.showMessageDialog(this, "Death info updated successfully!");
                    loadDeaths();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update death info.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a death record first.");
        }
    }

    private void deleteDeath(){
        int row = table.getSelectedRow();
        if(row>=0){
            int id=Integer.parseInt(tableModel.getValueAt(row,0).toString());
            if(deathDAO.deleteDeath(id)){
                JOptionPane.showMessageDialog(this,"Deleted successfully!");
                loadDeaths();
            }else JOptionPane.showMessageDialog(this,"Failed to delete.");
        }else JOptionPane.showMessageDialog(this,"Select a death record first.");
    }
}
