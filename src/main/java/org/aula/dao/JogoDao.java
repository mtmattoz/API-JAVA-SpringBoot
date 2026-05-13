package org.aula.dao;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.model.Jogo;
import org.springframework.stereotype.Repository;
//import org.springframework.stereotype.Repository;//

import javax.swing.text.html.parser.Entity;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class JogoDao {
    private static final AtomicLong ID_SEQ = new AtomicLong(0L);

    public Jogo create(Jogo jogo){
        return JpaConnection.executeInTransaction(entityManager ->{
            entityManager.persist(jogo);
            return jogo;
        });
    }

    public Jogo findById(Long id){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try {
            return entityManager.find(Jogo.class , id);
        } finally {
            entityManager.close();
        }
    }

    public List<Jogo> findAll(){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try{
            return entityManager.createQuery("from Jogo", Jogo.class).getResultList();
        }finally {
            entityManager.close();
        }
    }

    public Jogo update(Jogo jogo){
        return JpaConnection.executeInTransaction(entityManager -> entityManager.merge(jogo));
    }

    public boolean DeleteById(long id){
        return JpaConnection.executeInTransaction(entityManager -> {
            Jogo jogo = entityManager.find(Jogo.class, id);
            if (jogo != null){
                entityManager.remove(jogo);
                return true;
            }
            return false;
        });
    }
    public long nextId() {
        return ID_SEQ.incrementAndGet();
    }

}

