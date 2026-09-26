package com.example.evidencia_cesba;

import android.graphics.Bitmap;

public class Evidencia {
    private String dia;
    private String mes;
    private String anio;
    private String titulo;
    private String descripcion;
    private Bitmap imagen;

    public Evidencia(String dia, String mes, String anio, String titulo, String descripcion, Bitmap imagen) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.imagen = imagen;
    }

    public String getDia() {
        return dia;
    }

    public String getMes() {
        return mes;
    }

    public String getAnio() {
        return anio;
    }

    public String getFechaFormateada() {
        return dia + "/" + mes + "/" + anio;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Bitmap getImagen() {
        return imagen;
    }
}
