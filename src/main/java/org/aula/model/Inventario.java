package org.aula.model;

import jakarta.persistence.Id;

import java.util.List;

public class Inventario extends Partida{

    @Id
    private Long id;
    private Integer quantidade;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    private Jogador jogador;
    private List<Item> itens;

    @Override
    public Jogador getJogador() {
        return jogador;
    }

    @Override
    public void setJogador(Jogador jogador) {
        this.jogador = jogador;
    }

    public List<Item> getItem() {
        return itens;
    }

    public void setItem(List<Item> item) {
        this.itens = item;
    }

    public void addItem(Item item){
        getItem().add(item);
        item.setInventario(this);
    }
    public void removeItem(Item item){
        getItem().remove(item);
        item.setInventario(null);
    }
}
