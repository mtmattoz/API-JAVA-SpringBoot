package org.aula.dao;

import org.aula.model.Partida;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PartidaDaoTest {

    @BeforeEach
    void limparBanco() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveCriarPartida() {

        PartidaDao dao = new PartidaDao();

        Partida partida = new Partida();

        partida.setId(dao.nextId());
        partida.setData(LocalDate.now());
        partida.setPontuacao(500);

        dao.create(partida);

        assertNotNull(partida.getId());
    }

    @Test
    void deveBuscarPartidaPorId() {

        PartidaDao dao = new PartidaDao();

        Partida partida = new Partida();

        partida.setId(dao.nextId());
        partida.setData(LocalDate.now());
        partida.setPontuacao(250);

        dao.create(partida);

        Partida encontrada =
                dao.findById(partida.getId());

        assertNotNull(encontrada);

        assertEquals(
                250,
                encontrada.getPontuacao()
        );
    }

    @Test
    void deveAtualizarPartida() {

        PartidaDao dao = new PartidaDao();

        Partida partida = new Partida();

        partida.setId(dao.nextId());
        partida.setData(LocalDate.now());
        partida.setPontuacao(100);

        dao.create(partida);

        partida.setPontuacao(999);

        dao.update(partida);

        Partida atualizada =
                dao.findById(partida.getId());

        assertEquals(
                999,
                atualizada.getPontuacao()
        );
    }

    @Test
    void deveRemoverPartida() {

        PartidaDao dao = new PartidaDao();

        Partida partida = new Partida();

        partida.setId(dao.nextId());
        partida.setData(LocalDate.now());
        partida.setPontuacao(50);

        dao.create(partida);

        Long id = partida.getId();

        boolean removido =
                dao.DeleteById(id);

        assertTrue(removido);

        Partida removida =
                dao.findById(id);

        assertNull(removida);
    }
}