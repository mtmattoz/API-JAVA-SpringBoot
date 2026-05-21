package org.aula.model;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class PartidaCrudTest {

    @BeforeEach
    void limparDadosDeTeste() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveCriarPartidaNoBanco() {

        EntityManager entityManager =
                JpaConnection.getEntityManager();

        try {

            Partida partida = new Partida();

            partida.setId(1L);
            partida.setData(LocalDate.now());
            partida.setPontuacao(100);

            entityManager.getTransaction().begin();

            entityManager.persist(partida);

            entityManager.getTransaction().commit();

            assertEquals(
                    1L,
                    partida.getId()
            );

        } finally {
            entityManager.close();
        }
    }

    @Test
    void deveLerPartidaNoBanco() {

        EntityManager entityManager =
                JpaConnection.getEntityManager();

        Long id;

        try {

            Partida partida = new Partida();

            partida.setId(2L);
            partida.setData(LocalDate.now());
            partida.setPontuacao(200);

            entityManager.getTransaction().begin();

            entityManager.persist(partida);

            entityManager.getTransaction().commit();

            id = partida.getId();

            entityManager.clear();

            Partida recuperada =
                    entityManager.find(
                            Partida.class,
                            id
                    );

            assertNotNull(recuperada);

            assertEquals(
                    200,
                    recuperada.getPontuacao()
            );

        } finally {
            entityManager.close();
        }
    }

    @Test
    void deveAtualizarPartidaNoBanco() {

        EntityManager entityManager =
                JpaConnection.getEntityManager();

        Long id;

        try {

            Partida partida = new Partida();

            partida.setId(3L);
            partida.setData(LocalDate.now());
            partida.setPontuacao(300);

            entityManager.getTransaction().begin();

            entityManager.persist(partida);

            entityManager.getTransaction().commit();

            id = partida.getId();

            entityManager.getTransaction().begin();

            Partida atualizar =
                    entityManager.find(
                            Partida.class,
                            id
                    );

            atualizar.setPontuacao(999);

            entityManager.getTransaction().commit();

            entityManager.clear();

            Partida recuperada =
                    entityManager.find(
                            Partida.class,
                            id
                    );

            assertEquals(
                    999,
                    recuperada.getPontuacao()
            );

        } finally {
            entityManager.close();
        }
    }

    @Test
    void deveRemoverPartidaNoBanco() {

        EntityManager entityManager =
                JpaConnection.getEntityManager();

        Long id;

        try {

            Partida partida = new Partida();

            partida.setId(4L);
            partida.setData(LocalDate.now());
            partida.setPontuacao(50);

            entityManager.getTransaction().begin();

            entityManager.persist(partida);

            entityManager.getTransaction().commit();

            id = partida.getId();

            entityManager.getTransaction().begin();

            Partida remover =
                    entityManager.find(
                            Partida.class,
                            id
                    );

            entityManager.remove(remover);

            entityManager.getTransaction().commit();

            entityManager.clear();

            Partida recuperada =
                    entityManager.find(
                            Partida.class,
                            id
                    );

            assertNull(recuperada);

        } finally {
            entityManager.close();
        }
    }
}