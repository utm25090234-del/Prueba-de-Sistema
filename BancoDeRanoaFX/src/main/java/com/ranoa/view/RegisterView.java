package com.ranoa.view;

import com.ranoa.model.Client;
import com.ranoa.model.User;
import com.ranoa.service.AuthService;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class RegisterView implements Screen {

    private final Navigator navigator;
    private final AuthService authService;

    public RegisterView(Navigator navigator, AuthService authService) {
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
        PasswordField inputPassword2 = new PasswordField();
        inputPassword2.setMaxWidth(220);
        TextField inputCode = new TextField();
        inputCode.setMaxWidth(220);

        Button btnSave = new Button("Registrarme");
        Button btnBack = new Button("Volver");

        btnSave.setOnAction(e -> {
            //Deshabilitamos el botón mientras se valida la información
            btnSave.setDisable(true);
            try {
                User user = authService.register(inputName.getText(), inputPassword.getText(),
                        inputPassword2.getText(), inputCode.getText());
                String extra = "";
                if (user instanceof Client client) {
                    extra = "\nTu número de cuenta es: " + client.getAccount().getAccountNumber();
                }
                Ui.info("Has sido registrado con éxito, bienvenido: " + user.getName() + extra);
                navigator.goToHome(user);
            } catch (IllegalArgumentException ex) {
                Ui.error(ex.getMessage());
                btnSave.setDisable(false);
            }
        });

        btnBack.setOnAction(e -> navigator.goToLogin());

        layout.getChildren().addAll(
                Ui.title("Crear cuenta"),
                new Label("Usuario:"), inputName,
                new Label("Contraseña:"), inputPassword,
                new Label("Confirmar contraseña:"), inputPassword2,
                new Label("Código de administrador (opcional):"), inputCode,
                btnSave, btnBack);
        return layout;
    }
}
