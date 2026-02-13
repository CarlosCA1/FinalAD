package org.example.service;

import com.google.gson.Gson;
import org.example.model.Serie;
import org.example.repository.SerieRepository;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

@Service
public class SerieService {

    private final SerieRepository serieRepo;

    public SerieService (SerieRepository serieRepo){
        this.serieRepo = serieRepo;
    }

    public void crearActualizarSerie(Serie a){
        serieRepo.save(a);
    }

    public void eliminarSerie(){
        serieRepo.deleteAll();
    }

    public List<Serie> buscarAllSeries(){
        return serieRepo.findAll();
    }

    public boolean bajarJson(){
        List<Serie> lista = buscarAllSeries();
        Gson gson = new Gson();
        try(FileWriter escritor = new FileWriter("series.json")){
            String json = gson.toJson(lista);
            escritor.write(json);
        } catch (IOException e){
            System.out.println("Erro: " + e.getMessage());
            return false;
        }
        return true;
    }
}
