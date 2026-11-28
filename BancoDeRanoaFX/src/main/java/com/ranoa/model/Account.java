package com.ranoa.model;

import java.util.ArrayList;
import java.util.List;

//La cuenta solo sabe cuánto dinero tiene y sus movimientos
public class Account {

    private final String number;
    private double balance;
    private final List<Movement> history = new ArrayList<>();

    public Account(String number, double balance) {
        this.number = number;
        this.balance = balance;
    }

    public String getNumber() {
        return number;
    }

    public double getBalance() {
        return balance;
    }

    public List<Movement> getHistory() {
        return history;
    }

    public void add(double amount, Movement movement) {
        balance += amount;
        history.add(movement);
    }

    public void subtract(double amount, Movement movement) {
        balance -= amount;
        history.add(movement);
    }
}
