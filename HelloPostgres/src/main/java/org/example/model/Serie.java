package org.example.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "series")
public class Serie {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="idserie")
    private Long idserie;

    @Column(name="titulo")
    private String titulo;

    @Column(name="anolanzamento")
    private int anolanzamento;

    @Column(name="ambientacion")
    private String ambientacion;

    @Column(name="publico")
    private String publico;

    @OneToMany(mappedBy="idserie", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<Personaxe> personaxes;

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
}
