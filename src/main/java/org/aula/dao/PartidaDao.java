package org.aula.dao;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.model.Partida;
import org.springframework.stereotype.Repository;
//import org.springframework.stereotype.Repository;//

import javax.swing.text.html.parser.Entity;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PartidaDao {
    private static final AtomicLong ID_SEQ = new AtomicLong(0L);

    public Partida create(Partida partida){
        return JpaConnection.executeInTransaction(entityManager ->{
            entityManager.persist(partida);
            return partida;
        });
    }

    public Partida findById(Long id){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try {
            return entityManager.find(Partida.class , id);
        } finally {
            entityManager.close();
        }
    }

    public List<Partida> findAll(){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try{
            return entityManager.createQuery("from Partida", Partida.class).getResultList();
        }finally {
            entityManager.close();
        }
    }

    public Partida update(Partida partida){
        return JpaConnection.executeInTransaction(entityManager -> entityManager.merge(partida));
    }

    public boolean DeleteById(long id){
        return JpaConnection.executeInTransaction(entityManager -> {
            Partida partida = entityManager.find(Partida.class, id);
            if (partida != null){
                entityManager.remove(partida);
                return true;
            }
            return false;
        });
    }
    public long nextId() {
        return ID_SEQ.incrementAndGet();
    }

}

