package org.mismascotas.model;

public class ReglasMascota {

    public static final double PESO_MAXIMO = 100.0;

    public static boolean nombreValido(String nombre) {
        return nombre.trim().length() >= 2;
    }

    public static boolean pesoValido(String peso) {
        try {
            double p = Double.parseDouble(peso);
            return p > 0 && p <= PESO_MAXIMO;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
