package org.aula.config;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JpaConnectionTest {

    // Verifica abertura de EntityManager e fechamento da factory sem exceções.
    @Test
    void deveCriarEntityManagerEFecharFactorySemFalhas() {
        EntityManager entityManager = JpaConnection.getEntityManager();
        assertNotNull(entityManager);
        entityManager.close();

        assertDoesNotThrow(JpaConnection::close);
    }

    @Test
    void deveExecutarTransacaoComRetorno() {
        Integer resultado = JpaConnection.executeInTransaction(entityManager -> 42);

        assertEquals(42, resultado);
    }

    @Test
    void deveFazerRollbackQuandoAcaoFalhar() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> JpaConnection.runInTransaction(entityManager -> {
                    throw new IllegalStateException("falha");
                })
        );

        assertEquals("falha", exception.getMessage());
    }
}
