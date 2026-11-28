package com.ranoa.model;

//Un cliente es un usuario que además tiene una cuenta
public class Client extends User {

    private final Account account;

    public Client(int id, String name, String password, Account account) {
        super(id, name, password);
        this.account = account;
    }

    public Account getAccount() {
        return account;
    }

    @Override
    public String getRole() {
        return "Cliente";
    }
}
