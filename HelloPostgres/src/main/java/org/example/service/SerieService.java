package org.example.service;

import org.example.model.Personaxe;
import org.example.model.Serie;
import org.example.repository.PersonaxeRepository;
import org.example.repository.SerieRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class SerieService {

    @Autowired
    private SerieRepository serieRepository;

    public List<Serie> findAll() {
        return serieRepository.findAll();
    }

    public Optional<Serie> findById(Long id) {
        return serieRepository.findById(id);
    }

    public List<Serie> findByTitulo(String titulo) {
        return serieRepository.findByTitulo(titulo);
    }

    public Serie save(Serie serie) {
        return serieRepository.save(serie);
    }

    public boolean existsById(Long id) {
        return serieRepository.existsById(id);
    }

    public void deleteById(Long id) {
        serieRepository.deleteById(id);
    }
}