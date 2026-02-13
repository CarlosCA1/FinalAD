package org.example.model;

import java.util.List;

public class SanrioUniverse {

    private String id;

    private List<Serie> series;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Serie> getSeries() {
        return series;
    }

    public void setSeries(List<Serie> series) {
        this.series = series;
    }
}