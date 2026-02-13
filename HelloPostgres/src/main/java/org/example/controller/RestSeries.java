package org.example.controller;

import org.example.model.Serie;
import org.example.model.Personaxe;
import org.example.service.PersonaxeService;
import org.example.service.SerieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RestSeries.MAPPING)
public class RestSeries {

    public static final String MAPPING = "/postgres/series";

    @Autowired
    private SerieService serieService;
    @Autowired
    private PersonaxeService personaxeService;


    @GetMapping
    public List<Serie> getAll() {
        return serieService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Serie> getById(@PathVariable Long id) {
        return serieService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/titulo/{titulo}")
    public List<Serie> getByTitulo(@PathVariable String titulo) {
        return serieService.findByTitulo(titulo);
    }

    @PostMapping
    public ResponseEntity<Serie> create(@RequestBody Serie serie) {
        Serie gardado = serieService.save(serie);
        return ResponseEntity.ok(gardado);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!serieService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        serieService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}