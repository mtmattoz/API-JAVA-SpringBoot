package org.aula.dao;

import jakarta.persistence.EntityManager;
import org.aula.config.JpaConnection;
import org.aula.model.Inventario;
import org.springframework.stereotype.Repository;
//import org.springframework.stereotype.Repository;//

import javax.swing.text.html.parser.Entity;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
@Repository
public class InventarioDao {
    private static final AtomicLong ID_SEQ = new AtomicLong(2000L);

    public Inventario create(Inventario inventario){
        return JpaConnection.executeInTransaction(entityManager ->{
            entityManager.persist(inventario);
            return inventario;
        });
    }

    public Inventario findById(Long id){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try {
            return entityManager.find(Inventario.class , id);
        } finally {
            entityManager.close();
        }
    }

    public List<Inventario> findAll(){
        EntityManager entityManager = JpaConnection.getEntityManager();
        try{
            return entityManager.createQuery("from Inventario", Inventario.class).getResultList();
        }finally {
            entityManager.close();
        }
    }

    public Inventario update(Inventario inventario){
        return JpaConnection.executeInTransaction(entityManager -> entityManager.merge(inventario));
    }

    public boolean DeleteById(long id){
        return JpaConnection.executeInTransaction(entityManager -> {
            Inventario inventario = entityManager.find(Inventario.class, id);
            if (inventario != null){
                entityManager.remove(inventario);
                return true;
            }
            return false;
        });
    }
    public long nextId() {
        return ID_SEQ.incrementAndGet();
    }

}
