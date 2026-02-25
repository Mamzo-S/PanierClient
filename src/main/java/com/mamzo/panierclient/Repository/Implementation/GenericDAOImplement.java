package com.mamzo.panierclient.Repository.Implementation;

import com.mamzo.panierclient.Repository.GenericDAO;
import com.mamzo.panierclient.config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class GenericDAOImplement<T> implements GenericDAO<T> {
    private Class<T> type;

    public GenericDAOImplement(Class<T> type) {
        this.type = type;
    }

    @Override
    public void save(T entity) {
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(T entity) {
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        em.merge(entity);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(T entity) {
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        em.remove(em.merge(entity));
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<T> getAll() {
        EntityManager em = FactoryJPA.getManager();
        List<T> datas = em.createQuery("from "+type.getSimpleName(),type).getResultList();

        em.close();
        return datas;
    }
}
