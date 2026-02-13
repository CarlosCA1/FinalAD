package org.example;

import org.example.model.Personaxe;
import org.example.model.Serie;
import org.example.service.ConexionService;
import org.example.service.SerieService;
import org.example.service.SerieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Secuencia {

    @Autowired
    private ConexionService conexionService;
    @Autowired
    private SerieService serieService;

    public void executar() {
        Serie serie1 = new Serie();

        serie1.setTitulo("Hello Kitty & Friends");
        serie1.setAnolanzamento(2010);
        serie1.setAmbientacion("Sanrio Town");
        serie1.setPublico("Todos os públicos");

        ArrayList<Personaxe> personaxes = new ArrayList<>();
        Personaxe p1 = new Personaxe();
        p1.setNome("Hello Kitty");
        p1.setNome("Protagonista");

        Personaxe p2 = new Personaxe();
        p2.setNome("My Melody");
        p2.setNome("Amiga");

        Personaxe p3 = new Personaxe();
        p3.setNome("Kuromi");
        p3.setNome("Rival");

        Personaxe p4 = new Personaxe();
        p4.setNome("Cinnamoroll");
        p4.setNome("Amigo");

        personaxes.add(p1);
        personaxes.add(p2);
        personaxes.add(p3);
        personaxes.add(p4);

        serie1.setPersonaxes(personaxes);

        Serie creada = conexionService.createSerie(serie1);
        System.out.println("Serie creada con título " + serie1.getTitulo());

        Serie serie2 = conexionService.getSerieById(2L);
        serieService.crearActualizarSerie(serie2);
        System.out.println("Serie 2 lida e inserida");

        List<Serie> serie3 = conexionService.getSerieByTitulo("My Melody Adventures");

        for (Serie s : serie3) {
            serieService.crearActualizarSerie(s);
        }

        System.out.println("Serie 3 lida e inserida");

        List<Serie> todas = conexionService.getAllSeries();
        for (Serie s: todas){
            serieService.crearActualizarSerie(s);
        }

        System.out.println("Creado documento por cada serie");

        /*
        Serie sanrioUniverse = new Serie();
        sanrioUniverse.setTitulo("SanrioUniverse");
        sanrioUniverse.setAnolanzamento(0);
        sanrioUniverse.setAmbientacion("ambientación");
        sanrioUniverse.setPublico("público");

        serieService.crearActualizarSerie(sanrioUniverse);

        System.out.println("Creado sanrioUniverse");

         */

        boolean exportado = serieService.bajarJson();
        if(exportado){
            System.out.println("Json exportado");
        }

        serieService.eliminarSerie();
        System.out.println("Borrados datos de Mongo");

        conexionService.deleteSerieById(creada.getIdserie());
        System.out.println("Borrados datos de Postgres");
    }
}
