package com.ranoa.view;

import com.ranoa.model.Admin;
import com.ranoa.model.Client;
import com.ranoa.model.User;
import com.ranoa.service.AuthService;
import com.ranoa.service.BankService;

import javafx.scene.Scene;
import javafx.stage.Stage;

//Solo se encarga de cambiar de pantalla
public class Navigator {

    private final Stage stage;
    private final AuthService authService;
    private final BankService bankService;

    public Navigator(Stage stage, AuthService authService, BankService bankService) {
        this.stage = stage;
        this.authService = authService;
        this.bankService = bankService;
    }

    public void show(Screen screen) {
        stage.setScene(new Scene(screen.build(), 600, 500));
    }

    public void goToLogin() {
        show(new LoginView(this, authService));
    }

    public void goToRegister() {
        show(new RegisterView(this, authService));
    }

    //Envía al usuario a su pantalla según su rol
    public void goToHome(User user) {
        if (user instanceof Admin) {
            show(new AdminView(this, bankService, user));
        } else if (user instanceof Client client) {
            show(new ClientView(this, bankService, client));
        }
    }
}
