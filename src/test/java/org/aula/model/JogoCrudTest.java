package org.aula.model;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JogoCrudTest {

    @BeforeEach
    void limparDadosDeTeste() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveAtualizarJogoNoBanco() {

        EntityManager entityManager = JpaConnection.getEntityManager();
        Long id;

        try {

            Jogo jogo = new Jogo();
            jogo.setNome("Fifa");
            jogo.setGenero("Esporte");

            entityManager.getTransaction().begin();
            entityManager.persist(jogo);
            entityManager.getTransaction().commit();

            id = jogo.getId();

            entityManager.getTransaction().begin();

            Jogo atualizar = entityManager.find(Jogo.class, id);
            atualizar.setNome("EA FC");

            entityManager.getTransaction().commit();

            entityManager.clear();

            Jogo recuperado = entityManager.find(Jogo.class, id);

            assertEquals("EA FC", recuperado.getNome());

        } finally {
            entityManager.close();
        }
    }

    @Test
    void deveRemoverJogoNoBanco() {

        EntityManager entityManager = JpaConnection.getEntityManager();
        Long id;

        try {

            Jogo jogo = new Jogo();
            jogo.setNome("Excluir");
            jogo.setGenero("Teste");

            entityManager.getTransaction().begin();
            entityManager.persist(jogo);
            entityManager.getTransaction().commit();

            id = jogo.getId();

            entityManager.getTransaction().begin();

            Jogo remover = entityManager.find(Jogo.class, id);
            entityManager.remove(remover);

            entityManager.getTransaction().commit();

            entityManager.clear();

            Jogo recuperado = entityManager.find(Jogo.class, id);

            assertNull(recuperado);

        } finally {
            entityManager.close();
        }
    }
}