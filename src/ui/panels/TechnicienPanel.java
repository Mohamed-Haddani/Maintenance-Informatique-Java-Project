package ui.panels;

import dao.TechnicienDao;
import dao.impl.TechnicienDaoJdbc;
import model.Technicien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TechnicienPanel extends JPanel {

    private JTextField txtNom;
    private JTextField txtSpecialite;
    private JTextField txtEmail;
    private JTable table;
    private DefaultTableModel tableModel;

    private TechnicienDao technicienDao = new TechnicienDaoJdbc();
    private Integer selectedId = null;

    public TechnicienPanel() {
        setLayout(new BorderLayout());

        // -------- FORM --------
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Technicien"));

        form.add(new JLabel("Nom"));
        txtNom = new JTextField();
        form.add(txtNom);

        form.add(new JLabel("Spécialité"));
        txtSpecialite = new JTextField();
        form.add(txtSpecialite);

        form.add(new JLabel("Email"));
        txtEmail = new JTextField();
        form.add(txtEmail);

        JButton btnAdd = new JButton("Ajouter");
        JButton btnUpdate = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");

        form.add(btnAdd);
        form.add(btnUpdate);
        form.add(btnDelete);

        add(form, BorderLayout.NORTH);

        // -------- TABLE --------
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Nom", "Spécialité", "Email"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();

        // -------- EVENTS --------
        btnAdd.addActionListener(e -> addTechnicien());
        btnUpdate.addActionListener(e -> updateTechnicien());
        btnDelete.addActionListener(e -> deleteTechnicien());

        table.getSelectionModel().addListSelectionListener(e -> fillFormFromTable());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Technicien> list = technicienDao.findAll();
        for (Technicien t : list) {
            tableModel.addRow(new Object[]{
                    t.getId(), t.getNom(), t.getSpecialite(), t.getEmail()
            });
        }
    }

    private void addTechnicien() {
        Technicien t = new Technicien(
                null,
                txtNom.getText(),
                txtSpecialite.getText(),
                txtEmail.getText()
        );
        technicienDao.create(t);
        clearForm();
        loadData();
    }

    private void updateTechnicien() {
        if (selectedId == null) return;

        Technicien t = new Technicien(
                selectedId,
                txtNom.getText(),
                txtSpecialite.getText(),
                txtEmail.getText()
        );
        technicienDao.update(t);
        clearForm();
        loadData();
    }

    private void deleteTechnicien() {
        if (selectedId == null) return;
        technicienDao.delete(selectedId);
        clearForm();
        loadData();
    }

    private void fillFormFromTable() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        selectedId = (Integer) tableModel.getValueAt(row, 0);
        txtNom.setText((String) tableModel.getValueAt(row, 1));
        txtSpecialite.setText((String) tableModel.getValueAt(row, 2));
        txtEmail.setText((String) tableModel.getValueAt(row, 3));
    }

    private void clearForm() {
        selectedId = null;
        txtNom.setText("");
        txtSpecialite.setText("");
        txtEmail.setText("");
        table.clearSelection();
    }
}
