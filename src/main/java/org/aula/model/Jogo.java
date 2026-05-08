package org.aula.model;

import jakarta.persistence.Id;

import java.util.Date;
import java.util.List;

public class Jogo {
    @Id
    private Long id;
    private String nome;
    private String genero;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    private List<Partida> partidas;

    public List<Partida> getPartidas() {
        return partidas;
    }

    public void setPartidas(List<Partida> partidas) {
        this.partidas = partidas;
    }


    public void addPartida(Partida partida){
        getPartidas().add(partida);
        partida.setJogo(this);
    }
    public void removePartida(Partida partida){
        getPartidas().remove(partida);
        partida.setJogo(null);
    }

}
