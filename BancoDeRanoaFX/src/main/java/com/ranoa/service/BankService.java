package com.ranoa.service;

import com.ranoa.model.Account;
import com.ranoa.model.Client;
import com.ranoa.model.Movement;
import com.ranoa.model.User;
import com.ranoa.repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

//Reglas de negocio del banco (depósitos, retiros, transferencias, admin)
public class BankService {

    public static final double WITHDRAW_FEE = 17.0; //comisión del oxxo

    private final UserRepository repository;

    public BankService(UserRepository repository) {
        this.repository = repository;
    }

    public void deposit(Client client, String amountText) {
        double amount = Validator.parseAmount(amountText);
        client.getAccount().add(amount, new Movement("Depósito", amount, "Depósito en ventanilla", LocalDate.now()));
    }

    public void withdraw(Client client, String amountText) {
        double amount = Validator.parseAmount(amountText);
        double total = amount + WITHDRAW_FEE;
        checkBalance(client.getAccount(), total);
        client.getAccount().subtract(total, new Movement("Retiro", total, "Incluye comisión de $" + WITHDRAW_FEE, LocalDate.now()));
    }

    public void transfer(Client from, String accountNumber, String amountText) {
        double amount = Validator.parseAmount(amountText);
        Client to = repository.findByAccount(accountNumber.trim())
                .orElseThrow(() -> new IllegalArgumentException("La cuenta destino no existe"));
        if (to == from) {
            throw new IllegalArgumentException("No puedes transferirte a tu propia cuenta");
        }
        checkBalance(from.getAccount(), amount);
        LocalDate today = LocalDate.now();
        from.getAccount().subtract(amount, new Movement("Transferencia enviada", amount, "A " + to.getAccount().getAccountNumber(), today));
        to.getAccount().add(amount, new Movement("Transferencia recibida", amount, "De " + from.getAccount().getAccountNumber(), today));
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public double getBalanceOf(String accountNumber) {
        return repository.findByAccount(accountNumber.trim())
                .orElseThrow(() -> new IllegalArgumentException("La cuenta no existe"))
                .getAccount().getBalance();
    }

    //Solo se pueden eliminar clientes con saldo en 0
    public void deleteUser(User user) {
        if (user instanceof Client client && client.getAccount().getBalance() != 0) {
            throw new IllegalArgumentException("Solo se pueden eliminar usuarios con saldo en $0");
        }
        if (!(user instanceof Client)) {
            throw new IllegalArgumentException("No se pueden eliminar administradores");
        }
        repository.delete(user);
    }

    private void checkBalance(Account account, double amount) {
        if (account.getBalance() < amount) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
    }
}
