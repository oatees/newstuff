package com.example.banking;

import javax.swing.*;
import java.awt.*;

public class CompanyInfo extends JPanel {
    private final JTextField companyNameField;
    private final JTextField companyAddressField;

    public CompanyInfo() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Company Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Company Name:"), gbc);

        gbc.gridx = 1;
        companyNameField = new JTextField(15);
        add(companyNameField, gbc);

        // Company Address
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Company Address:"), gbc);

        gbc.gridx = 1;
        companyAddressField = new JTextField(15);
        add(companyAddressField, gbc);
    }

    public String getCompanyName() {
        return companyNameField.getText().trim();
    }

    public String getCompanyAddress() {
        return companyAddressField.getText().trim();
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        companyNameField.setEnabled(enabled);
        companyAddressField.setEnabled(enabled);
    }

    public void clearFields() {
        companyNameField.setText("");
        companyAddressField.setText("");
    }
}
