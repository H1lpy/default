package ru.demo.pm02_02.repository;

import org.hibernate.Session;
import org.hibernate.Transaction;
import ru.demo.pm02_02.utils.HibernateSessionFactoryUtil;

import java.util.List;

public class BaseDao<T>{
    private Class<T> clazz;

    public BaseDao(Class<T> clazz) {this.clazz = clazz;}

    protected Session getCrrentSession(){
        return HibernateSessionFactoryUtil.getSessionFactory().getCurrentSession();
    }

    public void save(T entity){
        Session session = getCrrentSession();
        Transaction transaction = session.beginTransaction();
        session.persist(entity);
        transaction.commit();
        session.close();
    }

    public void update(T entity){
        Session session = getCrrentSession();
        Transaction transaction = session.beginTransaction();
        session.merge(entity);
        transaction.commit();
        session.close();
    }

    public void delete(T entity){
        Session session = getCrrentSession();
        Transaction transaction = session.beginTransaction();
        session.remove(entity);
        transaction.commit();
        session.close();
    }

    public T findById(int id){
        Session session = getCrrentSession();
        Transaction transaction = session.beginTransaction();
        T item  = session.get(clazz, id );
        session.close();
        return item;
    }

    public void deleteByID(int id){
        T entity = findById(id);
        if(entity != null){
            delete(entity);
        }
    }

    public List<T> findAll(){
        Session session = getCrrentSession();
        Transaction transaction = session.beginTransaction();
        List<T> items = session.createQuery("from " + clazz.getName(), clazz).list();
        session.close();
        return items;
    }
}
