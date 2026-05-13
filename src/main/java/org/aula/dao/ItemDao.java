package org.aula.dao;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.model.Item;
import org.springframework.stereotype.Repository;
//import org.springframework.stereotype.Repository;//

import javax.swing.text.html.parser.Entity;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ItemDao {
    private static final AtomicLong ID_SEQ = new AtomicLong(2000L);

    public Item create(Item item){
        return JpaConnection.executeInTransaction(entityManager ->{
            entityManager.persist(item);
            return item;
        });
    }

    public Item findById(Long id){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try {
            return entityManager.find(Item.class , id);
        } finally {
            entityManager.close();
        }
    }

    public List<Item> findAll(){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try{
            return entityManager.createQuery("from Item", Item.class).getResultList();
        }finally {
            entityManager.close();
        }
    }

    public Item update(Item item){
        return JpaConnection.executeInTransaction(entityManager -> entityManager.merge(item));
    }

    public boolean DeleteById(long id){
        return JpaConnection.executeInTransaction(entityManager -> {
            Item item = entityManager.find(Item.class, id);
            if (item != null){
                entityManager.remove(item);
                return true;
            }
            return false;
        });
    }
    public long nextId() {
        return ID_SEQ.incrementAndGet();
    }

}
