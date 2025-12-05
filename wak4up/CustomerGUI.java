package com.example.banking;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CustomerGUI extends JFrame {
    private ArrayList<Customer> customers = new ArrayList<>();
    private Customer currentCustomer;

    public CustomerGUI() {
        setTitle("Banking System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton createCustomerBtn = new JButton("Create Customer");
        createCustomerBtn.addActionListener(e -> showCustomerForm());

        JButton openAccountBtn = new JButton("Open Account GUI");
        openAccountBtn.addActionListener(e -> {
            if (currentCustomer != null) {
                new AccountGUI(currentCustomer).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Create a customer first.");
            }
        });

        add(createCustomerBtn);
        add(openAccountBtn);
        setSize(300, 150);
        setLocationRelativeTo(null);
    }

    private void showCustomerForm() {
        JTextField firstNameField = new JTextField(10);
        JTextField lastNameField = new JTextField(10);
        JTextField addressField = new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(0,1));
        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);
        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);
        panel.add(new JLabel("Address:"));
        panel.add(addressField);

        int result = JOptionPane.showConfirmDialog(this, panel,
                "Create Customer", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String address = addressField.getText().trim();

            if(firstName.isEmpty() || lastName.isEmpty() || address.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            currentCustomer = new Customer(firstName, lastName, address);
            customers.add(currentCustomer);
            JOptionPane.showMessageDialog(this, "Customer created: " + currentCustomer.getFullName());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CustomerGUI().setVisible(true));
    }
}
