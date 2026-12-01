package org.mismascotas.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "consejos")
public class Consejo {
    @PrimaryKey(autoGenerate = true)
    public int id;

    private String especie;
    private String titulo;
    private String descripcion;

    public Consejo(String especie, String titulo, String descripcion) {
        this.especie = especie;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public String getEspecie() { return especie; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
}
