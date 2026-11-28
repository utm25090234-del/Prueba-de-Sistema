package com.ranoa.view;

import com.ranoa.model.User;
import com.ranoa.service.AuthService;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class LoginView implements Screen {

    private final Navigator navigator;
    private final AuthService authService;

    public LoginView(Navigator navigator, AuthService authService) {
        this.navigator = navigator;
        this.authService = authService;
    }

    @Override
    public Parent build() {
        VBox layout = Ui.column();

        TextField inputName = new TextField();
        inputName.setMaxWidth(220);
        PasswordField inputPassword = new PasswordField();
        inputPassword.setMaxWidth(220);

        Button btnLogin = new Button("Iniciar sesión");
        Button btnRegister = new Button("Crear cuenta");

        btnLogin.setOnAction(e -> {
            try {
                User user = authService.login(inputName.getText(), inputPassword.getText());
                navigator.goToHome(user);
            } catch (IllegalArgumentException ex) {
                Ui.error(ex.getMessage());
            }
        });

        btnRegister.setOnAction(e -> navigator.goToRegister());

        layout.getChildren().addAll(
                Ui.title("Banco de Ranoa"),
                new Label("Usuario:"), inputName,
                new Label("Contraseña:"), inputPassword,
                btnLogin, btnRegister,
                new Label("Prueba: juan / Juan123!   ·   admin / Admin123!"));
        return layout;
    }
}
