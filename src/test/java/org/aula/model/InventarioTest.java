package org.aula.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InventarioTest {

    @Test
    void deveInicializarListaDeItens() {

        Inventario inventario = new Inventario();

        assertNotNull(inventario.getItens());

        assertTrue(inventario.getItens().isEmpty());
    }

    @Test
    void deveAdicionarItemNaLista() {

        Inventario inventario = new Inventario();

        Item item = new Item();

        inventario.getItens().add(item);

        assertEquals(1, inventario.getItens().size());

        assertSame(
                item,
                inventario.getItens().get(0)
        );
    }

    @Test
    void deveRemoverItemDaLista() {

        Inventario inventario = new Inventario();

        Item item = new Item();

        inventario.getItens().add(item);

        inventario.getItens().remove(item);

        assertTrue(inventario.getItens().isEmpty());
    }

    @Test
    void deveDefinirCamposBasicosDoInventario() {

        Inventario inventario = new Inventario();

        inventario.setId(1L);
        inventario.setQuantidade(10);

        assertEquals(1L, inventario.getId());

        assertEquals(
                10,
                inventario.getQuantidade()
        );
    }

    @Test
    void deveSetarListaDeItens() {

        Inventario inventario = new Inventario();

        List<Item> itens = new ArrayList<>();

        Item item = new Item();

        itens.add(item);

        inventario.setItens(itens);

        assertEquals(1, inventario.getItens().size());
    }
}