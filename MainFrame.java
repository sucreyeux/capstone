package lostandfound.ui;

import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Lost and Found System");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Report Lost Item", new LostTabPanel());
        tabs.add("Report Found Item", new FoundTabPanel());

        add(tabs);
    }

    public static void main(String[] args) {
        new MainFrame().setVisible(true);
    }
}
