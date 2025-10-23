package com.krakendevcl.radiokraken.modelos;

public class MisFavoritos {

    public void agregar(Audio audio) {
        if (audio.getClasificacion() >= 8) {
            System.out.println(audio.getTitulo() + " es uno de los favoritos del momento");
        } else {
            System.out.println(audio.getTitulo() + " va en camino a ser uno de los favoritos");
        }
    }
}
