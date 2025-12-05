package com.example.banking;

import javax.swing.*;
import java.awt.*;

public class AccountGUI extends JFrame {
    private Customer customer;

    public AccountGUI(Customer c) {
        customer = c;
        setTitle("Accounts for "+c.getFullName());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton createAccBtn = new JButton("Create Account");
        createAccBtn.addActionListener(e -> createAccount());

        JButton checkBalanceBtn = new JButton("Check Balances");
        checkBalanceBtn.addActionListener(e -> showBalances());

        add(createAccBtn); add(checkBalanceBtn);
        setSize(300,150); setLocationRelativeTo(null);
    }

    private void createAccount() {
        String type = JOptionPane.showInputDialog(this,"Account Type (Savings/Cheque/Investment):");
        String depositStr = JOptionPane.showInputDialog(this,"Initial deposit:");
        if(type==null || depositStr==null) return;
        try {
            double deposit = Double.parseDouble(depositStr);
            String accNum = "ACC"+System.currentTimeMillis();
            Account acc=null;
            switch(type.toLowerCase()) {
                case "savings": acc=new SavingsAccount(accNum,deposit); break;
                case "cheque": acc=new ChequeAccount(accNum,deposit); break;
                case "investment": acc=new InvestmentAccount(accNum,deposit); break;
                default: JOptionPane.showMessageDialog(this,"Invalid account type."); return;
            }
            customer.addAccount(acc);
            JOptionPane.showMessageDialog(this,"Account created: "+acc.getAccountNumber());
        } catch(NumberFormatException e){ JOptionPane.showMessageDialog(this,"Invalid deposit."); }
    }

    private void showBalances() {
        StringBuilder sb = new StringBuilder();
        for(Account a : customer.getAccounts())
            sb.append(a.getAccountType()).append(" - ").append(a.getAccountNumber()).append(": BWP").append(a.getBalance()).append("\n");
        JOptionPane.showMessageDialog(this,sb.length()>0?sb:"No accounts.");
    }
}
