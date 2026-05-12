package org.aula.api.Jogo;

import io.swagger.v3.oas.annotations.media.Schema;
import org.aula.model.Jogo;

@Schema(description = "Dados retornados para um jogo")
public record JogoResponse (

        @Schema(description = "Identificar jogo", example = "1")
        Long id,
        @Schema(description = "Identificar nome", example = "Mateus")
        String nome,
        @Schema(description = "Identificar genero", example = "masculino")
        String genero

){

    public static JogoResponse fromEntity(Jogo jogo) {
        return new JogoResponse(
                jogo.getId(),
                jogo.getNome(),
                jogo.getGenero()
        );
    }

}