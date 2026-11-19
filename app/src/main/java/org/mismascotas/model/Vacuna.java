package org.mismascotas.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vacunas")
public class Vacuna {
    @PrimaryKey(autoGenerate = true)
    public int id;

    private int mascotaId;
    private String nombre;
    private String dosis;
    private String fecha;
    private String lote;

    public Vacuna(int mascotaId, String nombre, String dosis, String fecha, String lote) {
        this.mascotaId = mascotaId;
        this.nombre = nombre;
        this.dosis = dosis;
        this.fecha = fecha;
        this.lote = lote;
    }

    public int getMascotaId() { return mascotaId; }
    public String getNombre() { return nombre; }
    public String getDosis() { return dosis; }
    public String getFecha() { return fecha; }
    public String getLote() { return lote; }
}
