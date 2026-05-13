package org.aula.api.Partida;

import io.swagger.v3.oas.annotations.media.Schema;
import org.aula.model.Partida;

import java.time.LocalDate;
import java.util.Date;


@Schema(description = "Dados retornados para uma partida")
public record PartidaResponse (

    @Schema(description = "Identificar partida", example = "1")
    Long id,
    @Schema(description = "Identificar data", example = "2026/11/26")
    LocalDate data,
    @Schema(description = "Identificar pontuacao", example = "200")
    Integer pontuacao
){
    public static PartidaResponse fromEntity(Partida partida) {
        return new PartidaResponse(
                partida.getId(),
                partida.getData(),
                partida.getPontuacao()
        );
    }
}

