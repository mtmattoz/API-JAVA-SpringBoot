package org.aula.dao;

import org.aula.model.Inventario;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InventarioDaoTest {

    @BeforeEach
    void limparBanco() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveCriarInventario() {

        InventarioDao dao = new InventarioDao();

        Inventario inventario = new Inventario();

        inventario.setId(dao.nextId());
        inventario.setQuantidade(10);

        dao.create(inventario);

        assertNotNull(inventario.getId());
    }

    @Test
    void deveBuscarInventarioPorId() {

        InventarioDao dao = new InventarioDao();

        Inventario inventario = new Inventario();

        inventario.setId(dao.nextId());
        inventario.setQuantidade(5);

        dao.create(inventario);

        Inventario encontrado =
                dao.findById(inventario.getId());

        assertNotNull(encontrado);

        assertEquals(
                5,
                encontrado.getQuantidade()
        );
    }

    @Test
    void deveAtualizarInventario() {

        InventarioDao dao = new InventarioDao();

        Inventario inventario = new Inventario();

        inventario.setId(dao.nextId());
        inventario.setQuantidade(3);

        dao.create(inventario);

        inventario.setQuantidade(20);

        dao.update(inventario);

        Inventario atualizado =
                dao.findById(inventario.getId());

        assertEquals(
                20,
                atualizado.getQuantidade()
        );
    }

    @Test
    void deveRemoverInventario() {

        InventarioDao dao = new InventarioDao();

        Inventario inventario = new Inventario();

        inventario.setId(dao.nextId());
        inventario.setQuantidade(1);

        dao.create(inventario);

        Long id = inventario.getId();

        boolean removido =
                dao.DeleteById(id);

        assertTrue(removido);

        Inventario removidoInventario =
                dao.findById(id);

        assertNull(removidoInventario);
    }
}