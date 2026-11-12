package org.mismascotas.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "mascotas")
public class Mascota {
    @PrimaryKey(autoGenerate = true)
    public int id;

    private String nombre;
    private String especie;
    private String raza;
    private String sexo;
    private double peso;

    public Mascota(String nombre, String especie, String raza, String sexo, double peso) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.sexo = sexo;
        this.peso = peso;
    }

    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getRaza() { return raza; }
    public String getSexo() { return sexo; }
    public double getPeso() { return peso; }
}
