package com.ranoa.repository;

import com.ranoa.model.Account;
import com.ranoa.model.Admin;
import com.ranoa.model.Client;
import com.ranoa.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//Guarda los usuarios en memoria (se pierden al cerrar la app)
public class InMemoryUserRepository implements UserRepository {

    private final ArrayList<User> users = new ArrayList<>();

    public InMemoryUserRepository() {
        //Datos de prueba
        save(new Admin(nextId(), "admin", "Admin123!"));
        save(new Client(nextId(), "juan", "Juan123!", new Account("4152319876543210", 12450.75)));
        save(new Client(nextId(), "maria", "Maria123!", new Account("4152313849201122", 8320.10)));
        save(new Client(nextId(), "diego", "Diego123!", new Account("4152311190876543", 0)));
    }

    @Override
    public void save(User user) {
        users.add(user);
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public List<Client> findAllClients() {
        ArrayList<Client> clients = new ArrayList<>();
        for (User u : users) {
            if (u instanceof Client) {
                clients.add((Client) u);
            }
        }
        return clients;
    }

    @Override
    public Optional<User> findByName(String name) {
        for (User u : users) {
            if (u.getName().equals(name)) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Client> findByAccount(String accountNumber) {
        for (Client c : findAllClients()) {
            if (c.getAccount().getAccountNumber().equals(accountNumber)) {
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }

    @Override
    public void delete(User user) {
        users.remove(user);
    }

    @Override
    public int nextId() {
        int newId = 1;
        if (!users.isEmpty()) {
            newId = users.getLast().getId() + 1;
        }
        return newId;
    }
}
