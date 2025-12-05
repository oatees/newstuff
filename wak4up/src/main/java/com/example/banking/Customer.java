package com.example.banking;

import java.util.ArrayList;

public class Customer {
    private String firstName, lastName, address;
    private ArrayList<Account> accounts;

    public Customer(String f, String l, String a) {
        this.firstName = f;
        this.lastName = l;
        this.address = a;
        this.accounts = new ArrayList<>();
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public String getAddress() {
        return address;
    }
}