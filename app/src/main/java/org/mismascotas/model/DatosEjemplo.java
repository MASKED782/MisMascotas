package org.mismascotas.model;

import java.util.ArrayList;
import java.util.List;

public class DatosEjemplo {

    public static List<Mascota> getMascotas() {
        List<Mascota> datos = new ArrayList<>();
        datos.add(new Mascota("Firulais", "Perro", "Labrador", "Macho", 25.0));
        datos.add(new Mascota("Michi", "Gato", "Siamés", "Hembra", 4.2));
        datos.add(new Mascota("Rocky", "Perro", "Bulldog", "Macho", 18.5));
        datos.add(new Mascota("Luna", "Gato", "Persa", "Hembra", 3.8));
        datos.add(new Mascota("Piolín", "Ave", "Canario", "Macho", 0.03));
        return datos;
    }
}
