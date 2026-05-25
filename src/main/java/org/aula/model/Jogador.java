package org.aula.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Jogador")
public class Jogador {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "nickname")
    private String nickname;

    @Column(name = "email")
    private String email;

    @OneToMany(mappedBy = "jogador",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private List<Inventario> inventarios;

    @OneToMany(mappedBy = "jogador",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private List<Partida> partidas;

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

    public List<Inventario> getInventarios() {
        if(inventarios == null) inventarios = new ArrayList<>();
        return inventarios;
    }

    public void setInventarios(List<Inventario> inventarios) {
        this.inventarios = inventarios;
    }

    public List<Partida> getPartidas() {
        if(partidas == null) partidas = new ArrayList<>();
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

    public void addInventario(Inventario inventario){
        getInventarios().add(inventario);
        inventario.setJogador(this);
    }

    public void removeInventario(Inventario inventario){
        getInventarios().remove(inventario);
        inventario.setJogador(null);
    }
}