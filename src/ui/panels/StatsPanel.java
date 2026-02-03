package ui.panels;

import dao.InterventionDao;
import dao.impl.InterventionDaoJdbc;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class StatsPanel extends JPanel {

    private InterventionDao interventionDao = new InterventionDaoJdbc();

    public StatsPanel() {
        setLayout(new BorderLayout());

        // -------- PANNES FREQUENTES --------
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Type de panne", "Nombre"}, 0
        );
        JTable table = new JTable(model);

        List<Object[]> rows = interventionDao.pannesFrequentes();
        for (Object[] r : rows) {
            model.addRow(r);
        }

        add(new JScrollPane(table), BorderLayout.CENTER);

        // -------- GRAPH BUTTON --------
        JButton btnGraph = new JButton("Afficher interventions par mois");
        btnGraph.addActionListener(e -> showChart());
        add(btnGraph, BorderLayout.SOUTH);
    }

    private void showChart() {
        Map<String, Integer> data = interventionDao.countByMonth();

        JFrame f = new JFrame("Interventions par mois");
        f.setSize(500, 400);
        f.setLocationRelativeTo(null);
        f.add(new BarChartPanel(data));
        f.setVisible(true);
    }
}
