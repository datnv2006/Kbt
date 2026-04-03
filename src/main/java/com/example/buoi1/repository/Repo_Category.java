package com.example.buoi1.repository;

import com.example.buoi1.entity.Category;


import com.example.buoi1.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class Repo_Category {
    private Session s;
    public Repo_Category(){
        s= HibernateUtil.getFACTORY().openSession();
    }
    public List<Category> getAll(){
        return s.createQuery("select c from Category c").list();
    }
    public Category getOne(Long id){
        return s.find(Category.class, id);
    }
    public void add(Category c){
        try{
            s.getTransaction().begin();
            s.persist(c);
            s.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void update(Category c){
        try{
            s.getTransaction().begin();
            s.merge(c);
            s.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void delete(Long id){
        try{
            s.getTransaction().begin();
            s.delete(this.getOne(id));
            s.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
