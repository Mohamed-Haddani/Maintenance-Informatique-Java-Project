package ui.panels;

import dao.InterventionDao;
import dao.MachineDao;
import dao.TechnicienDao;
import dao.impl.InterventionDaoJdbc;
import dao.impl.MachineDaoJdbc;
import dao.impl.TechnicienDaoJdbc;
import model.Intervention;
import model.Machine;
import model.Technicien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class InterventionPanel extends JPanel {

    private JComboBox<Machine> cbMachine;
    private JComboBox<Technicien> cbTechnicien;
    private JTextField txtDate;
    private JTextField txtDuree;
    private JTextField txtType;

    private JTable table;
    private DefaultTableModel tableModel;

    private InterventionDao interventionDao = new InterventionDaoJdbc();
    private MachineDao machineDao = new MachineDaoJdbc();
    private TechnicienDao technicienDao = new TechnicienDaoJdbc();

    private Integer selectedId = null;

    public InterventionPanel() {
        setLayout(new BorderLayout());

        // -------- FORM --------
        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Intervention"));

        form.add(new JLabel("Machine"));
        cbMachine = new JComboBox<>();
        form.add(cbMachine);

        form.add(new JLabel("Technicien"));
        cbTechnicien = new JComboBox<>();
        form.add(cbTechnicien);

        form.add(new JLabel("Date (YYYY-MM-DD)"));
        txtDate = new JTextField();
        form.add(txtDate);

        form.add(new JLabel("Durée (minutes)"));
        txtDuree = new JTextField();
        form.add(txtDuree);

        form.add(new JLabel("Type"));
        txtType = new JTextField();
        form.add(txtType);

        JButton btnAdd = new JButton("Ajouter");
        JButton btnUpdate = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");

        form.add(btnAdd);
        form.add(btnUpdate);
        form.add(btnDelete);

        add(form, BorderLayout.NORTH);

        // -------- TABLE --------
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Date", "Machine", "Technicien", "Type", "Durée"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadCombos();
        loadData();

        // -------- EVENTS --------
        btnAdd.addActionListener(e -> addIntervention());
        btnUpdate.addActionListener(e -> updateIntervention());
        btnDelete.addActionListener(e -> deleteIntervention());

        table.getSelectionModel().addListSelectionListener(e -> fillFormFromTable());
    }

    private void loadCombos() {
        cbMachine.removeAllItems();
        for (Machine m : machineDao.findAll()) {
            cbMachine.addItem(m);
        }

        cbTechnicien.removeAllItems();
        for (Technicien t : technicienDao.findAll()) {
            cbTechnicien.addItem(t);
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Intervention> list = interventionDao.findAll();
        for (Intervention i : list) {
            tableModel.addRow(new Object[]{
                    i.getId(),
                    i.getDateIntervention(),
                    i.getMachine().getReference(),
                    i.getTechnicien().getNom(),
                    i.getType(),
                    i.getDureeMinutes()
            });
        }
    }

    private void addIntervention() {
        Intervention i = new Intervention(
                null,
                (Machine) cbMachine.getSelectedItem(),
                (Technicien) cbTechnicien.getSelectedItem(),
                Date.valueOf(txtDate.getText()),
                Integer.parseInt(txtDuree.getText()),
                txtType.getText()
        );
        interventionDao.create(i);
        clearForm();
        loadData();
    }

    private void updateIntervention() {
        if (selectedId == null) return;

        Intervention i = new Intervention(
                selectedId,
                (Machine) cbMachine.getSelectedItem(),
                (Technicien) cbTechnicien.getSelectedItem(),
                Date.valueOf(txtDate.getText()),
                Integer.parseInt(txtDuree.getText()),
                txtType.getText()
        );
        interventionDao.update(i);
        clearForm();
        loadData();
    }

    private void deleteIntervention() {
        if (selectedId == null) return;
        interventionDao.delete(selectedId);
        clearForm();
        loadData();
    }

    private void fillFormFromTable() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        selectedId = (Integer) tableModel.getValueAt(row, 0);
        txtDate.setText(tableModel.getValueAt(row, 1).toString());
        txtType.setText(tableModel.getValueAt(row, 4).toString());
        txtDuree.setText(tableModel.getValueAt(row, 5).toString());
    }

    private void clearForm() {
        selectedId = null;
        txtDate.setText("");
        txtType.setText("");
        txtDuree.setText("");
        table.clearSelection();
    }
}
