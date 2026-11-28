package org.mismascotas;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.mismascotas.model.ReglasSalud;

public class ReglasSaludTest {

    @Test
    public void fechaPasadaEsValida() {
        assertTrue(ReglasSalud.fechaValida("10/11/2026"));
    }

    @Test
    public void fechaFuturaNoEsValida() {
        assertFalse(ReglasSalud.fechaValida("01/01/2099"));
    }

    @Test
    public void fechaInexistenteNoEsValida() {
        assertFalse(ReglasSalud.fechaValida("31/02/2026"));
    }

    @Test
    public void fechaConFormatoIncorrectoNoEsValida() {
        assertFalse(ReglasSalud.fechaValida("2026-11-10"));
    }

    @Test
    public void costoCeroEsValido() {
        assertTrue(ReglasSalud.costoValido("0"));
    }

    @Test
    public void costoNegativoNoEsValido() {
        assertFalse(ReglasSalud.costoValido("-10"));
    }

    @Test
    public void costoMayorAlMaximoNoEsValido() {
        assertFalse(ReglasSalud.costoValido("5000.5"));
    }

    @Test
    public void costoConLetrasNoEsValido() {
        assertFalse(ReglasSalud.costoValido("cien"));
    }
}
