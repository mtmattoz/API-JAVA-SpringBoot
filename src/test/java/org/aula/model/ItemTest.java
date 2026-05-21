package org.aula.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {

    @Test
    void deveDefinirCamposBasicosDoItem() {

        Item item = new Item();

        item.setId(1L);
        item.setNome("Espada");
        item.setTipo("Arma");
        item.setValor(new BigDecimal("150"));

        assertEquals(1L, item.getId());

        assertEquals(
                "Espada",
                item.getNome()
        );

        assertEquals(
                "Arma",
                item.getTipo()
        );

        assertEquals(
                new BigDecimal("150"),
                item.getValor()
        );
    }

    @Test
    void deveRelacionarInventarioNoItem() {

        Item item = new Item();

        Inventario inventario = new Inventario();

        item.setInventario(inventario);

        assertSame(
                inventario,
                item.getInventario()
        );
    }
}