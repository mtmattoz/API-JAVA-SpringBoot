package org.aula.api.Item;

import io.swagger.v3.oas.annotations.media.Schema;
import org.aula.model.Item;

import java.math.BigDecimal;

@Schema(description = "Dados retornados para um item")
public record ItemResponse (

        @Schema(description = "Identificar item", example = "1")
        Long id,
        @Schema(description = "Identificar nome", example = "Espada")
        String nome,
        @Schema(description = "Identificar tipo", example = "Netherite")
        String tipo,
        @Schema(description = "Identificar valor", example = "500")
        BigDecimal valor

){

    public static ItemResponse fromEntity(Item item) {
        return new ItemResponse(
                item.getId(),
                item.getNome(),
                item.getTipo(),
                item.getValor()
        );




    }


}
