package com.krakendevcl.radiokraken.principal;

import com.krakendevcl.radiokraken.modelos.Cancion;
import com.krakendevcl.radiokraken.modelos.MisFavoritos;
import com.krakendevcl.radiokraken.modelos.Podcast;

public class Principal {

    public static void main(String[] args) {
        Cancion miCancion = new Cancion();
        miCancion.setTitulo("Forever");
        miCancion.setCantante("Kiss");

        Podcast miPodcast = new Podcast();
        miPodcast.setPresentador("Francisco Ackermann");
        miPodcast.setTitulo("Con Peras y Finanzas");

        //Canciones
        for (int i = 0; i < 100; i++) {
            miCancion.likes();
        }
        for (int i = 0; i < 2000; i++) {
            miCancion.reproducciones();
        }

        //Podcast
        for (int i = 0; i < 100; i++) {
            miPodcast.likes();
        }
        for (int i = 0; i < 8000; i++) {
            miPodcast.reproducciones();
        }

        System.out.println("Total reproducciones: " + miCancion.getTotalReproducciones());
        System.out.println("Total de likes: " + miCancion.getTotalLikes());

        MisFavoritos favoritos = new MisFavoritos();
        favoritos.agregar(miPodcast);
        favoritos.agregar(miCancion);
    }
}
