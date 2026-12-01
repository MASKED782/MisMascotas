package org.mismascotas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.mismascotas.model.Consejo;
import org.mismascotas.model.ConsejosIniciales;

import java.util.List;

public class ConsejosInicialesTest {

    private int contarPorEspecie(String especie) {
        int total = 0;
        for (Consejo c : ConsejosIniciales.lista()) {
            if (c.getEspecie().equals(especie)) {
                total++;
            }
        }
        return total;
    }

    @Test
    public void hayCatorceConsejos() {
        List<Consejo> consejos = ConsejosIniciales.lista();
        assertEquals(14, consejos.size());
    }

    @Test
    public void cadaEspecieTieneAlMenosDosConsejos() {
        assertTrue(contarPorEspecie("Perro") >= 2);
        assertTrue(contarPorEspecie("Gato") >= 2);
        assertTrue(contarPorEspecie("Ave") >= 2);
        assertTrue(contarPorEspecie("Conejo") >= 2);
        assertTrue(contarPorEspecie("Otro") >= 2);
    }
}
