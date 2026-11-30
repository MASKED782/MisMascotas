package org.mismascotas.model;

public class EventoHistorial {
    private String tipo;
    private String fecha;
    private String titulo;
    private String detalle;

    public EventoHistorial(String tipo, String fecha, String titulo, String detalle) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.titulo = titulo;
        this.detalle = detalle;
    }

    public String getTipo() { return tipo; }
    public String getFecha() { return fecha; }
    public String getTitulo() { return titulo; }
    public String getDetalle() { return detalle; }
}
