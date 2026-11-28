package com.ranoa.model;

import java.time.LocalDate;

//Un movimiento del historial
public record Movement(String type, double amount, String detail, LocalDate date) {

    @Override
    public String toString() {
        return date + "  |  " + type + "  |  $" + String.format("%.2f", amount) + "  |  " + detail;
    }
}
