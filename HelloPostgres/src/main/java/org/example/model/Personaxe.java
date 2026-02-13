package org.example.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name="personaxes")
public class Personaxe {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="idpersonaxe")
    private Long idpersonaxe;

    @Column(name="nome")
    private String nome;

    @Column(name="tipo")
    private String tipo;

    @ManyToOne
    @JoinColumn(name = "idserie")
    @JsonBackReference
    private Serie idserie;

    public Long getIdpersonaxe() {
        return idpersonaxe;
    }

    public void setIdpersonaxe(Long idpersonaxe) {
        this.idpersonaxe = idpersonaxe;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Serie getIdserie() {
        return idserie;
    }

    public void setIdserie(Serie idserie) {
        this.idserie = idserie;
    }
}
