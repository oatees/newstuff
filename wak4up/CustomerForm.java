package com.example.banking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CustomerForm extends JDialog {
    private JTextField firstNameField, lastNameField, addressField;
    private JButton submitBtn, cancelBtn;

    public CustomerForm(JFrame parent, ActionListener submitAction) {
        super(parent, "Create Customer", true);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        gbc.gridx=0; gbc.gridy=0; add(new JLabel("First Name:"), gbc);
        gbc.gridx=1; firstNameField = new JTextField(15); add(firstNameField, gbc);

        gbc.gridx=0; gbc.gridy=1; add(new JLabel("Last Name:"), gbc);
        gbc.gridx=1; lastNameField = new JTextField(15); add(lastNameField, gbc);

        gbc.gridx=0; gbc.gridy=2; add(new JLabel("Address:"), gbc);
        gbc.gridx=1; addressField = new JTextField(20); add(addressField, gbc);

        gbc.gridx=0; gbc.gridy=3; gbc.gridwidth=2;
        JPanel btnPanel = new JPanel();
        submitBtn = new JButton("Create"); cancelBtn = new JButton("Cancel");
        btnPanel.add(submitBtn); btnPanel.add(cancelBtn);
        add(btnPanel, gbc);

        if (submitAction != null) submitBtn.addActionListener(submitAction);
        cancelBtn.addActionListener(e -> dispose());

        pack(); setLocationRelativeTo(parent);
    }

    public void setSubmitAction(ActionListener action) { submitBtn.addActionListener(action); }

    public String getFirstName() { return firstNameField.getText().trim(); }
    public String getLastName() { return lastNameField.getText().trim(); }
    public String getAddress() { return addressField.getText().trim(); }
}
