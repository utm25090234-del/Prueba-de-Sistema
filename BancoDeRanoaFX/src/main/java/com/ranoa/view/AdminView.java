package com.ranoa.view;

import com.ranoa.model.Client;
import com.ranoa.model.User;
import com.ranoa.service.BankService;

import javafx.collections.FXCollections;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AdminView implements Screen {

    private final Navigator navigator;
    private final BankService bankService;
    private final User admin;

    private final ListView<User> usersList = new ListView<>();

    public AdminView(Navigator navigator, BankService bankService, User admin) {
        this.navigator = navigator;
        this.bankService = bankService;
        this.admin = admin;
    }

    @Override
    public Parent build() {
        VBox layout = Ui.column();

        //Solo mostramos nombre y número de cuenta
        usersList.setCellFactory(list -> new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(User user, boolean empty) {
                super.updateItem(user, empty);
                if (empty || user == null) {
                    setText(null);
                } else if (user instanceof Client client) {
                    setText(user.getName() + "  -  " + client.getAccount().getAccountNumber());
                } else {
                    setText(user.getName() + "  -  (" + user.getRole() + ")");
                }
            }
        });
        usersList.setPrefHeight(200);
        refresh();

        TextField inputAccount = new TextField();
        inputAccount.setPromptText("Número de cuenta");
        inputAccount.setMaxWidth(220);

        Button btnBalance = new Button("Ver saldo");
        Button btnDelete = new Button("Eliminar seleccionado");
        Button btnLogout = new Button("Cerrar sesión");

        btnBalance.setOnAction(e -> {
            try {
                Ui.info("Saldo de la cuenta: " + Ui.money(bankService.getBalanceOf(inputAccount.getText())));
            } catch (IllegalArgumentException ex) {
                Ui.error(ex.getMessage());
            }
        });

        btnDelete.setOnAction(e -> {
            User selected = usersList.getSelectionModel().getSelectedItem();
            if (selected == null) {
                Ui.error("Selecciona un usuario de la lista");
                return;
            }
            try {
                bankService.deleteUser(selected);
                refresh();
                Ui.info("Usuario eliminado");
            } catch (IllegalArgumentException ex) {
                Ui.error(ex.getMessage());
            }
        });

        btnLogout.setOnAction(e -> navigator.goToLogin());

        HBox balanceRow = new HBox(10, inputAccount, btnBalance);
        balanceRow.setAlignment(javafx.geometry.Pos.CENTER);

        layout.getChildren().addAll(
                Ui.title("Administrador: " + admin.getName()),
                new Label("Usuarios registrados:"), usersList,
                btnDelete,
                new Label("Consultar saldo de una cuenta:"), balanceRow,
                btnLogout);
        return layout;
    }

    private void refresh() {
        usersList.setItems(FXCollections.observableArrayList(bankService.getAllUsers()));
    }
}
