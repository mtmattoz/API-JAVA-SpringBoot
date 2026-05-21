package org.aula.support;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;

public final class TestDatabaseSupport {

    private TestDatabaseSupport() {
    }

    public static void clearDatabase() {
        EntityManager entityManager = JpaConnection.getEntityManager();

        try {
            entityManager.getTransaction().begin();

            // filhos primeiro
            entityManager.createQuery("delete from Item").executeUpdate();

            // pais depois
            entityManager.createQuery("delete from Inventario").executeUpdate();
            entityManager.createQuery("delete from Partida").executeUpdate();
            entityManager.createQuery("delete from Jogador").executeUpdate();
            entityManager.createQuery("delete from Jogo").executeUpdate();

            entityManager.getTransaction().commit();

        } catch (RuntimeException e) {

            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }

            throw e;

        } finally {
            entityManager.close();
        }
    }
}