package com.example.banking;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class BankingApp extends JFrame {
    private ArrayList<Customer> customers = new ArrayList<>();
    private Customer currentCustomer;

    public BankingApp() {
        setTitle("Simple Banking System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton createCustomerBtn = new JButton("Create Customer");
        createCustomerBtn.addActionListener(e -> createCustomer());

        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> loginCustomer());

        add(createCustomerBtn); add(loginBtn);
        setSize(300,150); setLocationRelativeTo(null);
    }

    private void createCustomer() {
        CustomerForm form = new CustomerForm(this, null); // create first
        form.setSubmitAction(e -> {
            String f = form.getFirstName();
            String l = form.getLastName();
            String a = form.getAddress();
            if (f.isEmpty() || l.isEmpty() || a.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields."); return;
            }
            currentCustomer = new Customer(f,l,a);
            customers.add(currentCustomer);
            JOptionPane.showMessageDialog(this,"Customer created: "+currentCustomer.getFullName());
            form.dispose();
        });
        form.setVisible(true);
    }

    private void loginCustomer() {
        if (customers.isEmpty()) {
            JOptionPane.showMessageDialog(this,"No customers exist. Create one first."); return;
        }

        String[] names = customers.stream().map(Customer::getFullName).toArray(String[]::new);
        String selected = (String) JOptionPane.showInputDialog(this,"Select customer:","Login",JOptionPane.PLAIN_MESSAGE,null,names,names[0]);
        if (selected != null) {
            currentCustomer = customers.stream().filter(c -> c.getFullName().equals(selected)).findFirst().orElse(null);
            if (currentCustomer != null) {
                JOptionPane.showMessageDialog(this,"Logged in as: "+currentCustomer.getFullName());
                new AccountGUI(currentCustomer).setVisible(true);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankingApp().setVisible(true));
    }
}
