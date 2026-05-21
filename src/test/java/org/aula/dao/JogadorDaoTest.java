package org.aula.dao;

import org.aula.model.Jogador;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JogadorDaoTest {

    @BeforeEach
    void limparBanco() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveCriarJogador() {

        JogadorDao dao = new JogadorDao();

        Jogador jogador = new Jogador();

        jogador.setId(dao.nextId());
        jogador.setNome("Lucas");
        jogador.setNickname("lucas123");
        jogador.setEmail("lucas@email.com");

        dao.create(jogador);

        assertNotNull(jogador.getId());
    }

    @Test
    void deveBuscarJogadorPorId() {

        JogadorDao dao = new JogadorDao();

        Jogador jogador = new Jogador();

        jogador.setId(dao.nextId());
        jogador.setNome("Pedro");
        jogador.setNickname("pedro123");
        jogador.setEmail("pedro@email.com");

        dao.create(jogador);

        Jogador encontrado =
                dao.findById(jogador.getId());

        assertNotNull(encontrado);

        assertEquals(
                "Pedro",
                encontrado.getNome()
        );
    }

    @Test
    void deveAtualizarJogador() {

        JogadorDao dao = new JogadorDao();

        Jogador jogador = new Jogador();

        jogador.setId(dao.nextId());
        jogador.setNome("Carlos");
        jogador.setNickname("carlos123");
        jogador.setEmail("carlos@email.com");

        dao.create(jogador);

        jogador.setNome("Carlos Atualizado");

        dao.update(jogador);

        Jogador atualizado =
                dao.findById(jogador.getId());

        assertEquals(
                "Carlos Atualizado",
                atualizado.getNome()
        );
    }

    @Test
    void deveRemoverJogador() {

        JogadorDao dao = new JogadorDao();

        Jogador jogador = new Jogador();

        jogador.setId(dao.nextId());
        jogador.setNome("Excluir");
        jogador.setNickname("teste");
        jogador.setEmail("teste@email.com");

        dao.create(jogador);

        Long id = jogador.getId();

        boolean removido =
                dao.DeleteById(id);

        assertTrue(removido);

        Jogador jogadorRemovido =
                dao.findById(id);

        assertNull(jogadorRemovido);
    }
}