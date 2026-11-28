package com.ranoa.repository;

import com.ranoa.model.Client;
import com.ranoa.model.User;

import java.util.List;
import java.util.Optional;

//CRUD de usuarios. Los servicios dependen de esta interfaz y no de la "base de datos" real
public interface UserRepository {

    //create
    void save(User user);

    //read
    List<User> findAll();

    List<Client> findAllClients();

    Optional<User> findByName(String name);

    Optional<Client> findByAccount(String accountNumber);

    //delete
    void delete(User user);

    int nextId();
}
