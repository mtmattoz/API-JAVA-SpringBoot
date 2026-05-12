package org.aula.api.Jogo;

import org.aula.model.Jogo;


public record JogoRequest (
        Long id,
        String nome,
        String genero
){
    public Jogo toEntity(){
        Jogo jogo = new Jogo();

        if (id != null){
            jogo.setId(id);
        }

        jogo.setNome("Mateus");
        jogo.setGenero("masculino");

        return jogo;
    }




}
