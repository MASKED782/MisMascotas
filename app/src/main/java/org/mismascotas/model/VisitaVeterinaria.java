package org.mismascotas.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "visitas")
public class VisitaVeterinaria {
    @PrimaryKey(autoGenerate = true)
    public int id;

    private int mascotaId;
    private String fecha;
    private String veterinario;
    private String motivo;
    private String diagnostico;
    private double costo;

    public VisitaVeterinaria(int mascotaId, String fecha, String veterinario, String motivo, String diagnostico, double costo) {
        this.mascotaId = mascotaId;
        this.fecha = fecha;
        this.veterinario = veterinario;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.costo = costo;
    }

    public int getMascotaId() { return mascotaId; }
    public String getFecha() { return fecha; }
    public String getVeterinario() { return veterinario; }
    public String getMotivo() { return motivo; }
    public String getDiagnostico() { return diagnostico; }
    public double getCosto() { return costo; }
}
