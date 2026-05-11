package org.aula;

import org.aula.config.JpaConnection;
import org.aula.model.*;

import java.math.BigDecimal;
import java.util.Date;
import org.aula.dao.*;

public class Main {
    public static void main (String []args){
        InventarioDao inventarioDao = new InventarioDao();
        ItemDao itemDao = new ItemDao();
        JogadorDao jogadorDao = new JogadorDao();
        JogoDao jogoDao = new JogoDao();
        PartidaDao partidaDao = new PartidaDao();

        try {
            Jogador jogador = new Jogador();
            jogador.setId(jogadorDao.nextId());
            jogador.setNome("Mateus");
            jogador.setNickname("mtzao");
            jogador.setEmail("mt@gmail.com");


            Jogo jogo = new Jogo();
            jogo.setId(jogoDao.nextId());
            jogo.setNome("Minecraft");
            jogo.setGenero("Sobrevivencia");

            Partida partida = new Partida();
            partida.setId(partidaDao.nextId());
            partida.setData(new Date(26 / 11 / 2005));
            partida.setPontuacao(1500);

            Item item = new Item();
            item.setId(itemDao.nextId());
            item.setNome("Espada");
            item.setTipo("Netherite");
            item.setValor(new BigDecimal(500));


            Inventario inventario = new Inventario();
            inventario.setId(inventarioDao.nextId());
            inventario.setQuantidade(3);

            inventario.addItem(item);
            jogador.addInventario(inventario);
            jogador.addPartida(partida);
            jogo.addPartida(partida);

            persistScenario(item, inventario, partida, jogador, jogo);

            System.out.println("Jogador: " + jogador.getNome());

            System.out.println("Jogo: " + jogo.getNome());

            System.out.println("Pontuação: " + partida.getPontuacao());

            System.out.println("Item: " + item.getNome());

            System.out.println("Quantidade no inventário: "
                    + inventario.getQuantidade());

            System.out.println("Dono do item: "
                    + inventario.getJogador().getNome());
        }finally {
            JpaConnection.close();
        }
    }

    // Remove todos os registros de uma entidade por JPQL.
    private static void deleteAllFromEntity(String entityName) {
        JpaConnection.runInTransaction(entityManager ->
                entityManager.createQuery("delete from " + entityName).executeUpdate()
        );
    }

    private static void deleteAllFromTable(String tableName) {
        JpaConnection.runInTransaction(entityManager ->
                entityManager.createNativeQuery("delete from " + tableName).executeUpdate()
        );
    }

    private static void persistScenario(Object... entities) {
        JpaConnection.runInTransaction(entityManager -> {
            for (Object entity : entities) {
                entityManager.persist(entity);
            }
        });
    }

}
