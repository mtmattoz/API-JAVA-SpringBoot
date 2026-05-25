package org.aula.model;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.support.TestDatabaseSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class JpaMappingIntegrationTest {

    @BeforeEach
    void limparBase() {
        TestDatabaseSupport.clearDatabase();
    }

    @Test
    void devePersistirGrafoDoSistema() {

        EntityManager entityManager = JpaConnection.getEntityManager();

        try {

            Jogador jogador = novoJogador(null, "Lucas");

            Jogo jogo = novoJogo(null, "Minecraft");

            Inventario inventario = novoInventario(null);

            Item item1 = novoItem(
                    null,
                    "Espada",
                    "Arma",
                    new BigDecimal("150")
            );

            Item item2 = novoItem(
                    null,
                    "Escudo",
                    "Defesa",
                    new BigDecimal("200")
            );

            Partida partida = novaPartida(6L);

            partida.setJogador(jogador);
            partida.setJogo(jogo);

            item1.setInventario(inventario);
            item2.setInventario(inventario);

            inventario.getItens().add(item1);
            inventario.getItens().add(item2);

            entityManager.getTransaction().begin();

            entityManager.persist(jogador);
            entityManager.persist(jogo);
            entityManager.persist(inventario);
            entityManager.persist(item1);
            entityManager.persist(item2);
            entityManager.persist(partida);

            entityManager.getTransaction().commit();

            entityManager.clear();

            Partida partidaDb =
                    entityManager.find(Partida.class, partida.getId());

            Inventario inventarioDb =
                    entityManager.find(Inventario.class, inventario.getId());

            assertNotNull(partidaDb);

            assertEquals(
                    "Lucas",
                    partidaDb.getJogador().getNome()
            );

            assertEquals(
                    "Minecraft",
                    partidaDb.getJogo().getNome()
            );

            assertEquals(
                    2,
                    inventarioDb.getItens().size()
            );

        } finally {
            entityManager.close();
        }
    }

    private Jogador novoJogador(Long id, String nome) {

        Jogador jogador = new Jogador();

        jogador.setId(id);
        jogador.setNome(nome);
        jogador.setNickname("nick_" + nome);
        jogador.setEmail(nome.toLowerCase() + "@email.com");

        return jogador;
    }

    private Jogo novoJogo(Long id, String nome) {

        Jogo jogo = new Jogo();

        jogo.setId(id);
        jogo.setNome(nome);
        jogo.setGenero("Aventura");

        return jogo;
    }

    private Inventario novoInventario(Long id) {

        Inventario inventario = new Inventario();

        inventario.setId(id);
        inventario.setQuantidade(2);

        return inventario;
    }

    private Item novoItem(
            Long id,
            String nome,
            String tipo,
            BigDecimal valor
    ) {

        Item item = new Item();

        item.setId(id);
        item.setNome(nome);
        item.setTipo(tipo);
        item.setValor(valor);

        return item;
    }

    private Partida novaPartida(Long id) {

        Partida partida = new Partida();

        partida.setId(id);
        partida.setData(LocalDate.now());
        partida.setPontuacao(500);

        return partida;
    }
}