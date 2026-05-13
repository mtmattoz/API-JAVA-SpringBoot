package org.aula.dao;


import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.model.Jogador;
import org.springframework.stereotype.Repository;
//import org.springframework.stereotype.Repository;//

import javax.swing.text.html.parser.Entity;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class JogadorDao {
    private static final AtomicLong ID_SEQ = new AtomicLong(2000L);

    public Jogador create(Jogador jogador){
        return JpaConnection.executeInTransaction(entityManager ->{
        entityManager.persist(jogador);
        return jogador;
        });
    }

    public Jogador findById(Long id){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try {
            return entityManager.find(Jogador.class , id);
        } finally {
            entityManager.close();
        }
    }

    public List<Jogador> findAll(){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try{
            return entityManager.createQuery("from Jogador", Jogador.class).getResultList();
        }finally {
            entityManager.close();
        }
    }

    public Jogador update(Jogador jogador){
        return JpaConnection.executeInTransaction(entityManager -> entityManager.merge(jogador));
    }

    public boolean DeleteById(long id){
        return JpaConnection.executeInTransaction(entityManager -> {
            Jogador jogador = entityManager.find(Jogador.class, id);
            if (jogador != null){
                entityManager.remove(jogador);
                return true;
            }
            return false;
        });
    }
    public long nextId() {
        return ID_SEQ.incrementAndGet();
    }

}
