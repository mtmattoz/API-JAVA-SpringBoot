package org.aula.model;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InventarioCrudTest {

    @BeforeEach
    void limparDadosDeTeste() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveCriarInventarioNoBanco() {

        EntityManager entityManager =
                JpaConnection.getEntityManager();

        try {

            Inventario inventario = new Inventario();

            inventario.setId(1L);
            inventario.setQuantidade(10);

            entityManager.getTransaction().begin();

            entityManager.persist(inventario);

            entityManager.getTransaction().commit();

            assertEquals(
                    1L,
                    inventario.getId()
            );

        } finally {
            entityManager.close();
        }
    }

    @Test
    void deveLerInventarioNoBanco() {

        EntityManager entityManager =
                JpaConnection.getEntityManager();

        Long id;

        try {

            Inventario inventario = new Inventario();

            inventario.setId(2L);
            inventario.setQuantidade(5);

            entityManager.getTransaction().begin();

            entityManager.persist(inventario);

            entityManager.getTransaction().commit();

            id = inventario.getId();

            entityManager.clear();

            Inventario recuperado =
                    entityManager.find(
                            Inventario.class,
                            id
                    );

            assertNotNull(recuperado);

            assertEquals(
                    5,
                    recuperado.getQuantidade()
            );

        } finally {
            entityManager.close();
        }
    }

    @Test
    void deveAtualizarInventarioNoBanco() {

        EntityManager entityManager =
                JpaConnection.getEntityManager();

        Long id;

        try {

            Inventario inventario = new Inventario();

            inventario.setId(3L);
            inventario.setQuantidade(3);

            entityManager.getTransaction().begin();

            entityManager.persist(inventario);

            entityManager.getTransaction().commit();

            id = inventario.getId();

            entityManager.getTransaction().begin();

            Inventario atualizar =
                    entityManager.find(
                            Inventario.class,
                            id
                    );

            atualizar.setQuantidade(20);

            entityManager.getTransaction().commit();

            entityManager.clear();

            Inventario recuperado =
                    entityManager.find(
                            Inventario.class,
                            id
                    );

            assertEquals(
                    20,
                    recuperado.getQuantidade()
            );

        } finally {
            entityManager.close();
        }
    }

    @Test
    void deveRemoverInventarioNoBanco() {

        EntityManager entityManager =
                JpaConnection.getEntityManager();

        Long id;

        try {

            Inventario inventario = new Inventario();

            inventario.setId(4L);
            inventario.setQuantidade(1);

            entityManager.getTransaction().begin();

            entityManager.persist(inventario);

            entityManager.getTransaction().commit();

            id = inventario.getId();

            entityManager.getTransaction().begin();

            Inventario remover =
                    entityManager.find(
                            Inventario.class,
                            id
                    );

            entityManager.remove(remover);

            entityManager.getTransaction().commit();

            entityManager.clear();

            Inventario recuperado =
                    entityManager.find(
                            Inventario.class,
                            id
                    );

            assertNull(recuperado);

        } finally {
            entityManager.close();
        }
    }
}