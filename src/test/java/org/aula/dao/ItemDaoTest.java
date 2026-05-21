package org.aula.dao;

import org.aula.model.Item;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ItemDaoTest {

    @BeforeEach
    void limparBanco() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveCriarItem() {

        ItemDao dao = new ItemDao();

        Item item = new Item();

        item.setId(dao.nextId());
        item.setNome("Espada");
        item.setTipo("Arma");
        item.setValor(new BigDecimal("150"));

        dao.create(item);

        assertNotNull(item.getId());
    }

    @Test
    void deveBuscarItemPorId() {

        ItemDao dao = new ItemDao();

        Item item = new Item();

        item.setId(dao.nextId());
        item.setNome("Escudo");
        item.setTipo("Defesa");
        item.setValor(new BigDecimal("200"));

        dao.create(item);

        Item encontrado =
                dao.findById(item.getId());

        assertNotNull(encontrado);

        assertEquals(
                "Escudo",
                encontrado.getNome()
        );
    }

    @Test
    void deveAtualizarItem() {

        ItemDao dao = new ItemDao();

        Item item = new Item();

        item.setId(dao.nextId());
        item.setNome("Arco");
        item.setTipo("Arma");
        item.setValor(new BigDecimal("300"));

        dao.create(item);

        item.setNome("Arco Lendario");

        dao.update(item);

        Item atualizado =
                dao.findById(item.getId());

        assertEquals(
                "Arco Lendario",
                atualizado.getNome()
        );
    }

    @Test
    void deveRemoverItem() {

        ItemDao dao = new ItemDao();

        Item item = new Item();

        item.setId(dao.nextId());
        item.setNome("Excluir");
        item.setTipo("Teste");
        item.setValor(new BigDecimal("10"));

        dao.create(item);

        Long id = item.getId();

        boolean removido =
                dao.DeleteById(id);

        assertTrue(removido);

        Item removidoItem =
                dao.findById(id);

        assertNull(removidoItem);
    }
}
