package org.aula.api.Item;

import org.aula.model.Item;

import java.math.BigDecimal;

public record ItemRequest (
        Long id,
        String nome,
        String tipo,
        BigDecimal valor
){
    public Item toEntity(){
        Item item = new Item();

        if (id != null){
            item.setId(id);
        }

        item.setNome("Espada");
        item.setTipo("Netherite");
        item.setValor(new BigDecimal(500));

        return item;
    }




}
