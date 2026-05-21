package org.aula.model;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JogadorCrudTest {

    @BeforeEach
    void limparDadosDeTeste() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveAtualizarJogadorNoBanco() {

        EntityManager entityManager = JpaConnection.getEntityManager();
        Long id;

        try {

            Jogador jogador = new Jogador();
            jogador.setNome("Lucas");
            jogador.setNickname("nick1");
            jogador.setEmail("teste@email.com");

            entityManager.getTransaction().begin();
            entityManager.persist(jogador);
            entityManager.getTransaction().commit();

            id = jogador.getId();

            entityManager.getTransaction().begin();

            Jogador atualizar = entityManager.find(Jogador.class, id);
            atualizar.setNome("Lucas Atualizado");

            entityManager.getTransaction().commit();

            entityManager.clear();

            Jogador recuperado = entityManager.find(Jogador.class, id);

            assertEquals("Lucas Atualizado", recuperado.getNome());

        } finally {
            entityManager.close();
        }
    }

    @Test
    void deveRemoverJogadorNoBanco() {

        EntityManager entityManager = JpaConnection.getEntityManager();
        Long id;

        try {

            Jogador jogador = new Jogador();
            jogador.setNome("Excluir");
            jogador.setNickname("nickExcluir");
            jogador.setEmail("excluir@email.com");

            entityManager.getTransaction().begin();
            entityManager.persist(jogador);
            entityManager.getTransaction().commit();

            id = jogador.getId();

            entityManager.getTransaction().begin();

            Jogador remover = entityManager.find(Jogador.class, id);
            entityManager.remove(remover);

            entityManager.getTransaction().commit();

            entityManager.clear();

            Jogador recuperado = entityManager.find(Jogador.class, id);

            assertNull(recuperado);

        } finally {
            entityManager.close();
        }
    }
}