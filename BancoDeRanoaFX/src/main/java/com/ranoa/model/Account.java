package com.ranoa.model;

import java.util.ArrayList;
import java.util.List;

//La cuenta solo sabe cuánto dinero tiene y sus movimientos
public class Account {

    private final String Cantidad;
    private double Balance;
    private final List<Movement> history = new ArrayList<>();

    public Account(String Cantidad, double balance) {
        this.Cantidad = Cantidad;
        this.Balance = balance;
    }

    public String getCantidad() {
        return Cantidad;
    }

    public double getBalance() {
        return Balance;
    }

    public List<Movement> getHistory() {
        return history;
    }

    public void add(double amount, Movement movement) {
        Balance += amount;
        history.add(movement);
    }

    public void subtract(double amount, Movement movement) {
        Balance -= amount;
        history.add(movement);
    }

    public String getAccountNumber() {
    
        throw new UnsupportedOperationException("Unimplemented method 'getAccountNumber'");
    }
}
