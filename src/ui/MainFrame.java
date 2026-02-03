package ui;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import ui.panels.MachinePanel;
import ui.panels.TechnicienPanel;
import ui.panels.InterventionPanel;
import ui.panels.StatsPanel;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Maintenance Informatique");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Machines", new MachinePanel());
        tabs.addTab("Techniciens", new TechnicienPanel());
        tabs.addTab("Interventions", new InterventionPanel());
        tabs.addTab("Statistiques", new StatsPanel());

        add(tabs);
    }
}
