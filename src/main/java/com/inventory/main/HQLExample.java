package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.inventory.entity.Product;

public class HQLExample {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();
        var list1 = session.createQuery("from Product p order by p.price asc").list();

        System.out.println("Products sorted by price ASC:");

        list1.forEach(p -> System.out.println(p));
        
        var list2 = session.createQuery("from Product p order by p.price desc").list();

        System.out.println("Products sorted by price DESC:");

        list2.forEach(p -> System.out.println(p));
        
        var list3 = session.createQuery("from Product p order by p.quantity desc").list();

        System.out.println("Products sorted by quantity:");

        list3.forEach(p -> System.out.println(p));
        
        var page1 = session.createQuery("from Product")
                .setFirstResult(0)
                .setMaxResults(3)
                .list();

        System.out.println("First 3 products:");

        page1.forEach(p -> System.out.println(p));
        
        var page2 = session.createQuery("from Product")
                .setFirstResult(3)
                .setMaxResults(3)
                .list();

        System.out.println("Next 3 products:");

        page2.forEach(p -> System.out.println(p));
        
        Long total = (Long) session.createQuery("select count(p) from Product p")
                .uniqueResult();

        System.out.println("Total Products: " + total);
        
        Long available = (Long) session.createQuery(
                "select count(p) from Product p where p.quantity > 0")
                .uniqueResult();

        System.out.println("Available Products: " + available);
        
        Object[] price = (Object[]) session.createQuery(
                "select min(p.price), max(p.price) from Product p")
                .uniqueResult();

        System.out.println("Min Price: " + price[0]);
        System.out.println("Max Price: " + price[1]);
        
        var group = session.createQuery(
                "select p.description, count(p) from Product p group by p.description")
                .list();

        System.out.println("Products grouped by description:");

        group.forEach(System.out::println);
        
        var range = session.createQuery(
                "from Product p where p.price between 500 and 10000")
                .list();

        range.forEach(p -> System.out.println(p));
        
        session.createQuery("from Product p where p.name like 'L%'").list();
        
        session.createQuery("from Product p where p.name like '%r'").list();
        
        session.createQuery("from Product p where p.name like '%top%'").list();
        
        session.createQuery("from Product p where length(p.name)=5").list();
        
        session.getTransaction().commit();
        session.close();
        factory.close();
        
    }
}
