package org.aula.api.Jogador;

import org.aula.model.Jogador;


public record JogadorRequest (
        Long id,
        String nome,
        String nickname,
        String email
){
    public Jogador toEntity(){
        Jogador jogador = new Jogador();

        if (id != null){
            jogador.setId(id);
        }

        jogador.setNome("Mateus");
        jogador.setNickname("mtzao");
        jogador.setEmail("m@gmail.com");

        return jogador;
    }




}
