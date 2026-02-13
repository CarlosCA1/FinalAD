package org.example.model;

import java.util.List;

public class Serie {

    private Long idserie;
    private String titulo;
    private int anolanzamento;
    private String ambientacion;
    private String publico;

    private List<Personaxe> personaxes;

    private List<Serie> series;

    public Long getIdserie() {
        return idserie;
    }

    public void setIdserie(Long idserie) {
        this.idserie = idserie;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnolanzamento() {
        return anolanzamento;
    }

    public void setAnolanzamento(int anolanzamento) {
        this.anolanzamento = anolanzamento;
    }

    public String getAmbientacion() {
        return ambientacion;
    }

    public void setAmbientacion(String ambientacion) {
        this.ambientacion = ambientacion;
    }

    public String getPublico() {
        return publico;
    }

    public void setPublico(String publico) {
        this.publico = publico;
    }

    public List<Personaxe> getPersonaxes() {
        return personaxes;
    }

    public void setPersonaxes(List<Personaxe> personaxes) {
        this.personaxes = personaxes;
    }

    public List<Serie> getSeries() {
        return series;
    }

    public void setSeries(List<Serie> series) {
        this.series = series;
    }
}

