package org.aula.api.Inventario;

import io.swagger.v3.oas.annotations.media.Schema;
import org.aula.model.Inventario;

@Schema(description = "Dados retornados para um inventario")
public record InventarioResponse (

        @Schema(description = "Identificar inventario", example = "1")
        Long id,
        @Schema(description = "Identificar quantidade", example = "2")
        Integer quantidade

){

    public static InventarioResponse fromEntity(Inventario inventario) {
        return new InventarioResponse(
                inventario.getId(),
                inventario.getQuantidade()
        );




    }


}
