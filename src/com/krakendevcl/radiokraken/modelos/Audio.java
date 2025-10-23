package com.krakendevcl.radiokraken.modelos;

public class Audio {
    //Variables
    private String titulo;
    private int totalReproducciones;
    private int totalLikes;
    private int clasificacion;

    //Metodos
    public void likes() {
        this.totalLikes++;
    }

    public void reproducciones() {
        this.totalReproducciones++;
    }

    //Getters y Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getTotalReproducciones() {
        return totalReproducciones;
    }

    public void setTotalReproducciones(int totalReproducciones) {
        this.totalReproducciones = totalReproducciones;
    }

    public int getTotalLikes() {
        return totalLikes;
    }

    public void setTotalLikes(int totalLikes) {
        this.totalLikes = totalLikes;
    }

    public int getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(int clasificacion) {
        this.clasificacion = clasificacion;
    }
}
