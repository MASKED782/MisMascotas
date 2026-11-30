package org.mismascotas.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HistorialMedico {

    public static final String VACUNA = "Vacuna";
    public static final String VISITA = "Visita";
    public static final String MEDICAMENTO = "Medicamento";

    public static List<EventoHistorial> armar(List<Vacuna> vacunas, List<VisitaVeterinaria> visitas, List<Medicamento> medicamentos) {
        List<EventoHistorial> eventos = new ArrayList<>();

        for (Vacuna v : vacunas) {
            eventos.add(new EventoHistorial(VACUNA, v.getFecha(), v.getNombre(),
                    v.getDosis() + " - Lote " + v.getLote()));
        }
        for (VisitaVeterinaria v : visitas) {
            eventos.add(new EventoHistorial(VISITA, v.getFecha(), v.getMotivo(),
                    v.getVeterinario() + " - " + v.getDiagnostico()));
        }
        for (Medicamento m : medicamentos) {
            eventos.add(new EventoHistorial(MEDICAMENTO, m.getFechaInicio(), m.getNombre(),
                    m.getDosis() + " cada " + m.getFrecuenciaHoras() + " h por " + m.getDias() + " días"));
        }

        Collections.sort(eventos, new Comparator<EventoHistorial>() {
            @Override
            public int compare(EventoHistorial a, EventoHistorial b) {
                long fechaA = ReglasSalud.convertirFecha(a.getFecha());
                long fechaB = ReglasSalud.convertirFecha(b.getFecha());
                return Long.compare(fechaB, fechaA);
            }
        });
        return eventos;
    }
}
