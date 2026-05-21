package org.aula.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JogadorTest {

    @Test
    void deveDefinirCamposBasicosDoJogador() {

        Jogador jogador = new Jogador();

        jogador.setId(1L);
        jogador.setNome("Lucas");
        jogador.setNickname("lucas123");
        jogador.setEmail("lucas@email.com");

        assertEquals(1L, jogador.getId());
        assertEquals("Lucas", jogador.getNome());
        assertEquals("lucas123", jogador.getNickname());
        assertEquals("lucas@email.com", jogador.getEmail());
    }

    @Test
    void deveInicializarListaDeInventarios() {

        Jogador jogador = new Jogador();

        assertNotNull(jogador.getInventarios());
        assertTrue(jogador.getInventarios().isEmpty());
    }

    @Test
    void deveInicializarListaDePartidas() {

        Jogador jogador = new Jogador();

        assertNotNull(jogador.getPartidas());
        assertTrue(jogador.getPartidas().isEmpty());
    }

    @Test
    void deveAdicionarPartidaAoJogador() {

        Jogador jogador = new Jogador();

        Partida partida = new Partida();

        jogador.addPartida(partida);

        assertEquals(1, jogador.getPartidas().size());

        assertSame(
                jogador,
                partida.getJogador()
        );
    }

    @Test
    void deveRemoverPartidaDoJogador() {

        Jogador jogador = new Jogador();

        Partida partida = new Partida();

        jogador.addPartida(partida);

        jogador.removePartida(partida);

        assertTrue(jogador.getPartidas().isEmpty());

        assertNull(partida.getJogador());
    }

    @Test
    void deveAdicionarInventarioAoJogador() {

        Jogador jogador = new Jogador();

        Inventario inventario = new Inventario();

        jogador.addInventario(inventario);

        assertEquals(1, jogador.getInventarios().size());

        assertSame(
                jogador,
                inventario.getJogador()
        );
    }

    @Test
    void deveRemoverInventarioDoJogador() {

        Jogador jogador = new Jogador();

        Inventario inventario = new Inventario();

        jogador.addInventario(inventario);

        jogador.removeInventario(inventario);

        assertTrue(jogador.getInventarios().isEmpty());

        assertNull(inventario.getJogador());
    }
}