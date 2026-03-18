package org.example;
import javax.swing.*;
import java.awt.*;

public class ViewPanel extends JPanel {

    private JLabel nameLabel;
    private JLabel lastNameLabel;
    private JLabel emailLabel;

    public ViewPanel(MainFrame frame) {
        setLayout(new GridLayout(4, 1, 10, 10));

        nameLabel = new JLabel();
        lastNameLabel = new JLabel();
        emailLabel = new JLabel();

        JButton backButton = new JButton("Powrót");

        add(nameLabel);
        add(lastNameLabel);
        add(emailLabel);
        add(backButton);

        backButton.addActionListener(e -> frame.showForm());
    }

    public void refreshData() {
        UserProfile profile = StorageManager.load();

        if (profile != null) {
            nameLabel.setText("Imię: " + profile.getFirstName());
            lastNameLabel.setText("Nazwisko: " + profile.getLastName());
            emailLabel.setText("Email: " + profile.getEmail());
        }
    }
}