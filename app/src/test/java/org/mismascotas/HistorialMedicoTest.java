package org.mismascotas;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.mismascotas.model.EventoHistorial;
import org.mismascotas.model.HistorialMedico;
import org.mismascotas.model.Medicamento;
import org.mismascotas.model.Vacuna;
import org.mismascotas.model.VisitaVeterinaria;

import java.util.ArrayList;
import java.util.List;

public class HistorialMedicoTest {

    @Test
    public void juntaVacunasVisitasYMedicamentos() {
        List<Vacuna> vacunas = new ArrayList<>();
        vacunas.add(new Vacuna(1, "Antirrábica", "Primera dosis", "10/11/2026", "L1"));
        List<VisitaVeterinaria> visitas = new ArrayList<>();
        visitas.add(new VisitaVeterinaria(1, "20/11/2026", "Clínica San Martín", "Control anual", "Sano", 50));
        List<Medicamento> medicamentos = new ArrayList<>();
        medicamentos.add(new Medicamento(1, "Amoxicilina", "5 ml", 8, "21/11/2026", 7));

        List<EventoHistorial> eventos = HistorialMedico.armar(vacunas, visitas, medicamentos);

        assertEquals(3, eventos.size());
    }

    @Test
    public void ordenaDelMasRecienteAlMasAntiguo() {
        List<Vacuna> vacunas = new ArrayList<>();
        vacunas.add(new Vacuna(1, "Antirrábica", "Primera dosis", "05/01/2026", "L1"));
        vacunas.add(new Vacuna(1, "Parvovirus", "Refuerzo anual", "15/11/2026", "L2"));
        List<VisitaVeterinaria> visitas = new ArrayList<>();
        visitas.add(new VisitaVeterinaria(1, "20/06/2026", "Clínica San Martín", "Control", "Sano", 50));

        List<EventoHistorial> eventos = HistorialMedico.armar(vacunas, visitas, new ArrayList<>());

        assertEquals("15/11/2026", eventos.get(0).getFecha());
        assertEquals("20/06/2026", eventos.get(1).getFecha());
        assertEquals("05/01/2026", eventos.get(2).getFecha());
    }

    @Test
    public void sinRegistrosElHistorialEstaVacio() {
        List<EventoHistorial> eventos = HistorialMedico.armar(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());

        assertEquals(0, eventos.size());
    }

    @Test
    public void fechaInvalidaQuedaAlFinal() {
        List<Vacuna> vacunas = new ArrayList<>();
        vacunas.add(new Vacuna(1, "Antirrábica", "Primera dosis", "ayer", "L1"));
        vacunas.add(new Vacuna(1, "Parvovirus", "Primera dosis", "01/03/2026", "L2"));

        List<EventoHistorial> eventos = HistorialMedico.armar(vacunas, new ArrayList<>(), new ArrayList<>());

        assertEquals("ayer", eventos.get(1).getFecha());
    }
}
