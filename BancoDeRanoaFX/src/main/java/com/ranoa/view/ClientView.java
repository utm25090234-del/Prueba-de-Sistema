package com.ranoa.view;

import com.ranoa.model.Client;
import com.ranoa.service.BankService;

import javafx.collections.FXCollections;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ClientView implements Screen {

    private final Navigator navigator;
    private final BankService bankService;
    private final Client client;

    private final Label lblBalance = new Label();
    private final ListView<Object> historyList = new ListView<>();

    public ClientView(Navigator navigator, BankService bankService, Client client) {
        this.navigator = navigator;
        this.bankService = bankService;
        this.client = client;
    }

    @Override
    public Parent build() {
        VBox layout = Ui.column();

        TextField inputAmount = new TextField();
        inputAmount.setPromptText("Monto");
        inputAmount.setMaxWidth(220);
        TextField inputAccount = new TextField();
        inputAccount.setPromptText("Cuenta destino (solo transferencias)");
        inputAccount.setMaxWidth(220);

        Button btnDeposit = new Button("Depositar");
        Button btnWithdraw = new Button("Retirar");
        Button btnTransfer = new Button("Transferir");
        Button btnLogout = new Button("Cerrar sesión");

        //Cada botón ejecuta una operación del servicio y refresca la pantalla
        btnDeposit.setOnAction(e -> run(() -> bankService.deposit(client, inputAmount.getText()), inputAmount, inputAccount));
        btnWithdraw.setOnAction(e -> run(() -> bankService.withdraw(client, inputAmount.getText()), inputAmount, inputAccount));
        btnTransfer.setOnAction(e -> run(() -> bankService.transfer(client, inputAccount.getText(), inputAmount.getText()), inputAmount, inputAccount));
        btnLogout.setOnAction(e -> navigator.goToLogin());

        historyList.setPrefHeight(180);
        refresh();

        layout.getChildren().addAll(
                Ui.title("Hola, " + client.getName()),
                new Label("Cuenta: " + client.getAccount().getAccountNumber()),
                lblBalance,
                inputAmount, inputAccount,
                new HBox(10, btnDeposit, btnWithdraw, btnTransfer),
                new Label("Historial de movimientos:"), historyList,
                btnLogout);
        ((HBox) layout.getChildren().get(5)).setAlignment(javafx.geometry.Pos.CENTER);
        return layout;
    }

    private void run(Runnable operation, TextField... fields) {
        try {
            operation.run();
            for (TextField f : fields) {
                f.clear();
            }
            refresh();
            Ui.info("Operación realizada con éxito");
        } catch (IllegalArgumentException ex) {
            Ui.error(ex.getMessage());
        }
    }

    private void refresh() {
        lblBalance.setText("Saldo: " + Ui.money(client.getAccount().getBalance()));
        historyList.setItems(FXCollections.observableArrayList(client.getAccount().getHistory().reversed().toArray()));
        if (client.getAccount().getHistory().isEmpty()) {
            historyList.setPlaceholder(new Label("Sin movimientos"));
        }
    }
}
