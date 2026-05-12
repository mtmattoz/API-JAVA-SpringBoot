package org.aula.api.Jogador;

import io.swagger.v3.oas.annotations.media.Schema;
import org.aula.model.Jogador;

import java.math.BigDecimal;

@Schema(description = "Dados retornados para um jogador")
public record JogadorResponse (

        @Schema(description = "Identificar jogador", example = "1")
        Long id,
        @Schema(description = "Identificar nome", example = "Mateus")
        String nome,
        @Schema(description = "Identificar nickname", example = "mtzao")
        String nickname,
        @Schema(description = "Identificar email", example = "m@gmail.com")
        String email

){

    public static JogadorResponse fromEntity(Jogador jogador) {
        return new JogadorResponse(
                jogador.getId(),
                jogador.getNome(),
                jogador.getNickname(),
                jogador.getEmail()
        );
    }

}