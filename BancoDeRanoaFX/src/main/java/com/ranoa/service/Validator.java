package com.ranoa.service;

//Solo se encarga de validar textos (regex)
public class Validator {

    private static final String NAME_REGEX = "^[a-z0-9]{4,20}$";
    private static final String PWD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%&*!?_.-]).{8,}$";

    public static void validateName(String name) {
        if (!name.matches(NAME_REGEX)) {
            throw new IllegalArgumentException("El usuario debe tener de 4 a 20 caracteres, solo letras minúsculas y números.");
        }
    }

    public static void validatePassword(String password) {
        if (!password.matches(PWD_REGEX)) {
            throw new IllegalArgumentException("La contraseña no cumple con los requerimientos básicos\nMínimo 8 caracteres\nAl menos una letra mayúscula\nAl menos una letra minúscula\nUn número\nUn caracter especial: @#$%&*!?_.-");
        }
    }

    public static double parseAmount(String text) {
        double amount;
        try {
            amount = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Solo se permiten números en el monto");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }
        return amount;
    }
}
