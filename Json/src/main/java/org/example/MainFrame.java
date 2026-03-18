package org.example;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private FormPanel formPanel;
    private ViewPanel viewPanel;

    public MainFrame() {
        setTitle("Profil użytkownika");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        formPanel = new FormPanel(this);
        viewPanel = new ViewPanel(this);

        mainPanel.add(formPanel, "form");
        mainPanel.add(viewPanel, "view");

        setContentPane(mainPanel);
        setVisible(true);
    }

    public void showView() {
        viewPanel.refreshData();
        cardLayout.show(mainPanel, "view");
    }

    public void showForm() {
        cardLayout.show(mainPanel, "form");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}