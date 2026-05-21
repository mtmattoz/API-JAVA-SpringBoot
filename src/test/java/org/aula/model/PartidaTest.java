package org.aula.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class PartidaTest {

    @Test
    void deveDefinirCamposBasicosDaPartida() {

        Partida partida = new Partida();

        LocalDate data = LocalDate.now();

        partida.setId(1L);
        partida.setData(data);
        partida.setPontuacao(500);

        assertEquals(1L, partida.getId());

        assertEquals(
                data,
                partida.getData()
        );

        assertEquals(
                500,
                partida.getPontuacao()
        );
    }

    @Test
    void deveRelacionarJogadorNaPartida() {

        Partida partida = new Partida();

        Jogador jogador = new Jogador();

        partida.setJogador(jogador);

        assertSame(
                jogador,
                partida.getJogador()
        );
    }

    @Test
    void deveRelacionarJogoNaPartida() {

        Partida partida = new Partida();

        Jogo jogo = new Jogo();

        partida.setJogo(jogo);

        assertSame(
                jogo,
                partida.getJogo()
        );
    }
}