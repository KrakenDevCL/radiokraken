package com.krakendevcl.radiokraken.modelos;

public class Cancion extends Audio {
    //Variables
    private String album;
    private String cantante;
    private String genero;

    //Metodos
    @Override
    public int getClasificacion() {
        if (getTotalLikes() > 5000) {
            return 8;
        } else {
            return 4;
        }
    }

    //Getters y Setters
    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getCantante() {
        return cantante;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
