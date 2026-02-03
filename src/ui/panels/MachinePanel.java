package ui.panels;

import dao.MachineDao;
import dao.impl.MachineDaoJdbc;
import model.Machine;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MachinePanel extends JPanel {

    private JTextField txtReference;
    private JTextField txtType;
    private JTextField txtEtat;
    private JTable table;
    private DefaultTableModel tableModel;

    private MachineDao machineDao = new MachineDaoJdbc();
    private Integer selectedId = null;

    public MachinePanel() {
        setLayout(new BorderLayout());

        // -------- FORM --------
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Machine"));

        form.add(new JLabel("Référence"));
        txtReference = new JTextField();
        form.add(txtReference);

        form.add(new JLabel("Type"));
        txtType = new JTextField();
        form.add(txtType);

        form.add(new JLabel("État"));
        txtEtat = new JTextField();
        form.add(txtEtat);

        JButton btnAdd = new JButton("Ajouter");
        JButton btnUpdate = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");

        form.add(btnAdd);
        form.add(btnUpdate);
        form.add(btnDelete);

        add(form, BorderLayout.NORTH);

        // -------- TABLE --------
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Référence", "Type", "État"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();

        // -------- EVENTS --------
        btnAdd.addActionListener(e -> addMachine());
        btnUpdate.addActionListener(e -> updateMachine());
        btnDelete.addActionListener(e -> deleteMachine());

        table.getSelectionModel().addListSelectionListener(e -> fillFormFromTable());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Machine> machines = machineDao.findAll();
        for (Machine m : machines) {
            tableModel.addRow(new Object[]{
                    m.getId(), m.getReference(), m.getType(), m.getEtat()
            });
        }
    }

    private void addMachine() {
        Machine m = new Machine(
                null,
                txtReference.getText(),
                txtType.getText(),
                txtEtat.getText()
        );
        machineDao.create(m);
        clearForm();
        loadData();
    }

    private void updateMachine() {
        if (selectedId == null) return;

        Machine m = new Machine(
                selectedId,
                txtReference.getText(),
                txtType.getText(),
                txtEtat.getText()
        );
        machineDao.update(m);
        clearForm();
        loadData();
    }

    private void deleteMachine() {
        if (selectedId == null) return;
        machineDao.delete(selectedId);
        clearForm();
        loadData();
    }

    private void fillFormFromTable() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        selectedId = (Integer) tableModel.getValueAt(row, 0);
        txtReference.setText((String) tableModel.getValueAt(row, 1));
        txtType.setText((String) tableModel.getValueAt(row, 2));
        txtEtat.setText((String) tableModel.getValueAt(row, 3));
    }

    private void clearForm() {
        selectedId = null;
        txtReference.setText("");
        txtType.setText("");
        txtEtat.setText("");
        table.clearSelection();
    }
}
