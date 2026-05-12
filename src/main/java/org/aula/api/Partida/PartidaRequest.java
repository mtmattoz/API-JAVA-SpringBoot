package org.aula.api.Partida;

import org.aula.model.Partida;

import java.util.Date;

public record PartidaRequest (

        Long id,
        Date data,
        Integer pontuacao

){
    public Partida toEntity(){
        Partida partida = new Partida();

        if (id != null){
            partida.setId(id);
        }

        partida.setData(new Date(26/11/2005));
        partida.setPontuacao(200);

        return partida;

    }
}
