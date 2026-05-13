package org.aula.api.Partida;

import org.aula.model.Partida;

import java.time.LocalDate;
import java.util.Date;

public record PartidaRequest (

        Long id,
        LocalDate data,
        Integer pontuacao

){
    public Partida toEntity(){
        Partida partida = new Partida();

        if (id != null){
            partida.setId(id);
        }

        partida.setData((data));
        partida.setPontuacao(pontuacao);

        return partida;

    }
}
