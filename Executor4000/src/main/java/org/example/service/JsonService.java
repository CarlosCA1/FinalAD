package org.example.service;

import com.google.gson.Gson;
import org.example.model.SanrioUniverse;
import org.example.model.Serie;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.util.List;

@Service
public class JsonService {

    public void exportarSanrioJson(List<SanrioUniverse> sanrioUniverse){
        Gson gson = new Gson();
        try (FileWriter escritor = new FileWriter("SanrioUniverse.json")){
            String json = gson.toJson(sanrioUniverse);
            escritor.write(json);
        } catch (Exception e) {
            System.out.println("Error al exportar. "+e.getMessage());
        }
    }

    public void exportarSeriesJson(List<Serie> series){
        Gson gson = new Gson();
        try (FileWriter escritor = new FileWriter("Series.json")){
            String json = gson.toJson(series);
            escritor.write(json);
        } catch (Exception e) {
            System.out.println("Error al exportar. "+e.getMessage());
        }
    }
}
