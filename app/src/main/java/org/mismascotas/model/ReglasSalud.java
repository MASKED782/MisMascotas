package org.mismascotas.model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReglasSalud {

    public static final double COSTO_MAXIMO = 5000.0;

    public static long convertirFecha(String fecha) {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        formato.setLenient(false);
        try {
            Date d = formato.parse(fecha.trim());
            return d.getTime();
        } catch (ParseException e) {
            return 0;
        }
    }

    public static boolean fechaValida(String fecha) {
        long f = convertirFecha(fecha);
        return f != 0 && f <= System.currentTimeMillis();
    }

    public static boolean frecuenciaValida(String horas) {
        try {
            int h = Integer.parseInt(horas);
            return h >= 1 && h <= 24;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean duracionValida(String dias) {
        try {
            int d = Integer.parseInt(dias);
            return d >= 1 && d <= 90;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static int totalTomas(int frecuenciaHoras, int dias) {
        return (24 / frecuenciaHoras) * dias;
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
