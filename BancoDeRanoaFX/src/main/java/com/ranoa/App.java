package com.ranoa;

import com.ranoa.repository.InMemoryUserRepository;
import com.ranoa.repository.UserRepository;
import com.ranoa.service.AuthService;
import com.ranoa.service.BankService;
import com.ranoa.view.Navigator;

import javafx.application.Application;
import javafx.stage.Stage;

/*
BANCO DE RANOA 
01.- Iniciar sesión como cliente o administrador
02.- Registrar clientes (y administradores con código)
03.- Cliente: consultar saldo, depositar, retirar (con comisión), transferir e historial
04.- Administrador: ver usuarios, ver saldo de una cuenta y eliminar usuarios con saldo en 0
*/

public class App extends Application {

    @Override
    public void start(Stage stage) {

        //Creamos las dependencias aquí y las inyectamos (D de SOLID)
        UserRepository repository = new InMemoryUserRepository();
        AuthService authService = new AuthService(repository);
        BankService bankService = new BankService(repository);

        Navigator navigator = new Navigator(stage, authService, bankService);

        stage.setTitle("Banco de Ranoa");
        navigator.goToLogin();
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
