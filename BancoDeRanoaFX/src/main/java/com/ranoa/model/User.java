package com.ranoa.model;

//Clase base de todos los usuarios, solo guarda sus datos
public abstract class User {

    private final int id;
    private final String name;
    private final String password;

    protected User(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean compare(String password) {
        return this.password.equals(password);
    }

    //Cada tipo de usuario dice qué rol tiene
    public abstract String getRole();
}
