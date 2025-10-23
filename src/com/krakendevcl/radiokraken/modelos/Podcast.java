package com.krakendevcl.radiokraken.modelos;

public class Podcast extends Audio {
    //Variables
    private String presentador;
    private String descripcion;

    //Metodos
    @Override
    public int getClasificacion() {
        if (getTotalReproducciones() >= 200) {
            return 9;
        } else {
            return 2;
        }
    }

    //Getters y Setters
    public String getPresentador() {
        return presentador;
    }

    public void setPresentador(String presentador) {
        this.presentador = presentador;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
