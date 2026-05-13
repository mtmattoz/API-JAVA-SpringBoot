package org.aula.api.Inventario;

import org.aula.model.Inventario;

public record InventarioRequest(

        Long id,
        Integer quantidade
){

    public Inventario toEntity(){
        Inventario inventario = new Inventario();

        if (id != null ){
            inventario.setId(id);
        }

        inventario.setQuantidade(quantidade);

        return inventario;
    }

}

