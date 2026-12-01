package com.ranoa.service;

import com.ranoa.model.Account;
import com.ranoa.model.Admin;
import com.ranoa.model.Client;
import com.ranoa.model.User;
import com.ranoa.repository.UserRepository;

import java.util.Random;

//Se encarga de iniciar sesión y registrar usuarios
public class AuthService {

    private static final String[] validCodes = {"Orsted", "Badigadi", "Laplace", "Randolph", "Gal Farion", "Kalman III"};

    private final UserRepository repository;

    public AuthService(UserRepository repository) {
        this.repository = repository;
    }
    //Iniciamos sesion ccon el nombre de usuario y contraseña,si no exixte el usuario o la contraseña es incorrecta se lanza una excepcion B
    public User login(String name, String password) {
        User user = repository.findByName(name.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("No hay una cuenta con los datos registrados"));
        if (!user.compare(password)) {
            throw new IllegalArgumentException("No se encontró al usuario con los datos ingresados");
        }
        return user;
    } 

    // se registra un usuario nuevo,si el usuario ingresa un codigo como adminsitrador ºº este se validay se registra como administrador o de lo contrario se registra como cliente.
    public User register(String name, String password, String password2, String adminCode) {
        name = name.toLowerCase();
        Validator.validateName(name);
        if (repository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("El nombre de usuario ya está registrado, elige otro");
        }
        Validator.validatePassword(password);
        if (!password.equals(password2)) {
            throw new IllegalArgumentException("Tus contraseñas no coinciden, vuelve a intentarlo");
        }

        User user;
        //Si escribió un código, intentamos registrarlo como administrador
        if (!adminCode.isBlank()) {
            if (!isValidCode(adminCode)) {
                throw new IllegalArgumentException("tu codigo para registrarte como administrador esta incorrecto ");
            }
            user = new Admin(repository.nextId(), name, password);
        } else {
            user = new Client(repository.nextId(), name, password, new Account(newAccountNumber(), 0));
        }
        repository.save(user);
        return user;
    }

    private boolean isValidCode(String code) {
        for (String c : validCodes) {
            if (c.equals(code)) {
                return true;
            }
        }
        return false;
    }

    private String newAccountNumber() {
        Random random = new Random();
        String number;
        do {
            number = "415231" + String.format("%010d", random.nextLong(10_000_000_000L));
        } while (repository.findByAccount(number).isPresent());
        return number;
    }
}
