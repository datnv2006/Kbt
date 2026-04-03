package com.example.buoi1.repository;

import com.example.buoi1.entity.Product;
import com.example.buoi1.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class Repo_Product {
    private Session session;
    public Repo_Product(){
        session= HibernateUtil.getFACTORY().openSession();
    }
    public List<Product> getAll(){
        return session.createQuery("select p from Product p").list();
    }
    public Product getOne(Long id){
        return session.find(Product.class, id);
    }
}
