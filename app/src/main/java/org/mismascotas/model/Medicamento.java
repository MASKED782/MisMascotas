package org.mismascotas.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "medicamentos")
public class Medicamento {
    @PrimaryKey(autoGenerate = true)
    public int id;

    private int mascotaId;
    private String nombre;
    private String dosis;
    private int frecuenciaHoras;
    private String fechaInicio;
    private int dias;

    public Medicamento(int mascotaId, String nombre, String dosis, int frecuenciaHoras, String fechaInicio, int dias) {
        this.mascotaId = mascotaId;
        this.nombre = nombre;
        this.dosis = dosis;
        this.frecuenciaHoras = frecuenciaHoras;
        this.fechaInicio = fechaInicio;
        this.dias = dias;
    }

    public int getMascotaId() { return mascotaId; }
    public String getNombre() { return nombre; }
    public String getDosis() { return dosis; }
    public int getFrecuenciaHoras() { return frecuenciaHoras; }
    public String getFechaInicio() { return fechaInicio; }
    public int getDias() { return dias; }
}
