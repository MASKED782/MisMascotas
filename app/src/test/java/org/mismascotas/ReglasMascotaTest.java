package org.mismascotas;

import org.junit.Test;
import org.mismascotas.model.ReglasMascota;

import static org.junit.Assert.*;

public class ReglasMascotaTest {

    @Test
    public void nombreConDosLetrasEsValido() {
        assertTrue(ReglasMascota.nombreValido("Bo"));
    }

    @Test
    public void nombreConUnaLetraNoEsValido() {
        assertFalse(ReglasMascota.nombreValido("A"));
    }

    @Test
    public void nombreSoloConEspaciosNoEsValido() {
        assertFalse(ReglasMascota.nombreValido("   "));
    }

    @Test
    public void pesoNormalEsValido() {
        assertTrue(ReglasMascota.pesoValido("12.5"));
    }

    @Test
    public void pesoCeroNoEsValido() {
        assertFalse(ReglasMascota.pesoValido("0"));
    }

    @Test
    public void pesoMayorA100NoEsValido() {
        assertFalse(ReglasMascota.pesoValido("150"));
    }

    @Test
    public void pesoIgualA100EsValido() {
        assertTrue(ReglasMascota.pesoValido("100"));
    }

    @Test
    public void pesoQueNoEsNumeroNoEsValido() {
        assertFalse(ReglasMascota.pesoValido("."));
    }
}
