package org.aula.model;


import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.util.List;

public class Jogador {
    @Id
    private Long id;
    private String nome;
    private String nickname;
    private String email;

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

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    private List<Inventario> inventarios;
    private List<Partida> partidas;

    public List<Inventario> getInventarios() {
        return inventarios;
    }

    public void setInventarios(List<Inventario> inventarios) {
        this.inventarios = inventarios;
    }

    public List<Partida> getPartidas() {
        return partidas;
    }

    public void setPartidas(List<Partida> partidas) {
        this.partidas = partidas;
    }

    public void addPartida(Partida partida){
        getPartidas().add(partida);
        partida.setJogador(this);
    }
    public void removePartida(Partida partida){
        getPartidas().remove(partida);
        partida.setJogador(null);
    }
}
