package org.mismascotas.model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReglasSalud {

    public static final double COSTO_MAXIMO = 5000.0;

    public static boolean fechaValida(String fecha) {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        formato.setLenient(false);
        try {
            Date d = formato.parse(fecha.trim());
            return !d.after(new Date());
        } catch (ParseException e) {
            return false;
        }
    }

    public static boolean costoValido(String costo) {
        try {
            double c = Double.parseDouble(costo);
            return c >= 0 && c <= COSTO_MAXIMO;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
