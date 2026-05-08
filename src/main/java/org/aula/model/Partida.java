package org.aula.model;

import jakarta.persistence.Id;

import java.util.Date;

public class Partida extends Jogador {
    @Id
    private Long id;
    private Date data;
    private Integer pontuacao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Integer getPontuacao() {
        return pontuacao;
    }

    public void setPontuacao(Integer pontuacao) {
        this.pontuacao = pontuacao;
    }
}
