package com.example.banking;

public abstract class Account {
    protected String accountNumber;
    protected double balance;

    public Account(String number, double deposit) {
        accountNumber = number;
        balance = deposit;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public abstract String getAccountType();
}

class SavingsAccount extends Account {
    public SavingsAccount(String number, double deposit) {
        super(number, deposit);
    }

    @Override
    public boolean withdraw(double amount) { return false; }

    @Override
    public String getAccountType() { return "Savings"; }
}

class ChequeAccount extends Account {
    public ChequeAccount(String number, double deposit) { super(number, deposit); }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= balance) { balance -= amount; return true; }
        return false;
    }

    @Override
    public String getAccountType() { return "Cheque"; }
}

class InvestmentAccount extends Account {
    public InvestmentAccount(String number, double deposit) { super(number, deposit); }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= balance) { balance -= amount; return true; }
        return false;
    }

    @Override
    public String getAccountType() { return "Investment"; }
}
