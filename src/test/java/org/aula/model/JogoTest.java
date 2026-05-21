package org.aula.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JogoTest {

    @Test
    void deveDefinirCamposBasicosDoJogo() {

        Jogo jogo = new Jogo();

        jogo.setId(1L);
        jogo.setNome("Minecraft");
        jogo.setGenero("Sandbox");

        assertEquals(1L, jogo.getId());
        assertEquals("Minecraft", jogo.getNome());
        assertEquals("Sandbox", jogo.getGenero());
    }
}