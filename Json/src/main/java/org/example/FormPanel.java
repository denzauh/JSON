package org.example;
import javax.swing.*;
import java.awt.*;

public class FormPanel extends JPanel {

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField emailField;

    public FormPanel(MainFrame frame) {
        setLayout(new GridLayout(4, 2, 10, 10));

        firstNameField = new JTextField();
        lastNameField = new JTextField();
        emailField = new JTextField();

        JButton saveButton = new JButton("Zapisz i dalej");

        add(new JLabel("Imię:"));
        add(firstNameField);

        add(new JLabel("Nazwisko:"));
        add(lastNameField);

        add(new JLabel("Email:"));
        add(emailField);

        add(saveButton);

        saveButton.addActionListener(e -> {
            UserProfile profile = new UserProfile(
                    firstNameField.getText(),
                    lastNameField.getText(),
                    emailField.getText()
            );

            StorageManager.save(profile);
            frame.showView();
        });
    }
}