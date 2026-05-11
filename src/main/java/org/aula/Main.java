package org.aula;

import org.aula.model.*;

import java.math.BigDecimal;
import java.util.Date;

public class Main {
    public static void main (String []args){
        Jogador jogador = new Jogador();
        jogador.setId(2000L);
        jogador.setNome("Mateus");
        jogador.setNickname("mtzao");
        jogador.setEmail("mt@gmail.com");


        Jogo jogo = new Jogo();
        jogo.setId(2000L);
        jogo.setNome("Minecraft");
        jogo.setGenero("Sobrevivencia");

        Partida partida = new Partida();
        partida.setId(2000L);
        partida.setData(new Date(26/11/2005));
        partida.setPontuacao(1500);

        Item item = new Item();
        item.setId(2000L);
        item.setNome("Espada");
        item.setTipo("Netherite");
        item.setValor(new BigDecimal(500));


        Inventario inventario = new Inventario();
        inventario.setId(2000L);
        inventario.setQuantidade(3);

        System.out.println("Jogador: " + jogador.getNome());

        System.out.println("Jogo: " + jogo.getNome());

        System.out.println("Pontuação: " + partida.getPontuacao());

        System.out.println("Item: " + item.getNome());

        System.out.println("Quantidade no inventário: "
                + inventario.getQuantidade());

        System.out.println("Dono do item: "
                + inventario.getJogador().getNome());

    }
}
