package org.aula.model;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ItemCrudTest {

    @BeforeEach
    void limparDadosDeTeste() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void deveCriarItemNoBanco() {

        EntityManager entityManager = JpaConnection.getEntityManager();

        try {

            Item item = new Item();
            item.setNome("Espada");
            item.setTipo("Arma");
            item.setValor(new BigDecimal("150.00"));

            entityManager.getTransaction().begin();
            entityManager.persist(item);
            entityManager.getTransaction().commit();

            assertNotNull(item.getId());

        } finally {
            entityManager.close();
        }
    }
}