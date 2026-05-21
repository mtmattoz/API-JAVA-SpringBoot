package org.aula.dao;

import org.aula.model.Jogo;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JogoDaoTest {

    @BeforeEach
    void limparBanco() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveCriarJogo() {

        JogoDao dao = new JogoDao();

        Jogo jogo = new Jogo();

        jogo.setId(dao.nextId());
        jogo.setNome("Minecraft");
        jogo.setGenero("Sandbox");

        dao.create(jogo);

        assertNotNull(jogo.getId());
    }

    @Test
    void deveBuscarJogoPorId() {

        JogoDao dao = new JogoDao();

        Jogo jogo = new Jogo();

        jogo.setId(dao.nextId());
        jogo.setNome("Valorant");
        jogo.setGenero("FPS");

        dao.create(jogo);

        Jogo encontrado =
                dao.findById(jogo.getId());

        assertNotNull(encontrado);

        assertEquals(
                "Valorant",
                encontrado.getNome()
        );
    }

    @Test
    void deveAtualizarJogo() {

        JogoDao dao = new JogoDao();

        Jogo jogo = new Jogo();

        jogo.setId(dao.nextId());
        jogo.setNome("Fifa");
        jogo.setGenero("Esporte");

        dao.create(jogo);

        jogo.setNome("EA FC");

        dao.update(jogo);

        Jogo atualizado =
                dao.findById(jogo.getId());

        assertEquals(
                "EA FC",
                atualizado.getNome()
        );
    }

    @Test
    void deveRemoverJogo() {

        JogoDao dao = new JogoDao();

        Jogo jogo = new Jogo();

        jogo.setId(dao.nextId());
        jogo.setNome("Excluir");
        jogo.setGenero("Teste");

        dao.create(jogo);

        Long id = jogo.getId();

        boolean removido =
                dao.DeleteById(id);

        assertTrue(removido);

        Jogo jogoRemovido =
                dao.findById(id);

        assertNull(jogoRemovido);
    }
}