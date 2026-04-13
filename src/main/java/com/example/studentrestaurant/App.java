package com.example.studentrestaurant;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class  App{
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class)
                .addAnnotatedClass(Dish.class)
                .addAnnotatedClass(Table.class)
                .buildSessionFactory();

        Session session = factory.getCurrentSession();

        try {
            session.beginTransaction();

            // Create students
            Student s1 = new Student("Alice");
            Student s2 = new Student("Bob");
            session.persist(s1);
            session.persist(s2);

            // Create dishes
            Dish d1 = new Dish("Pasta", 250);
            Dish d2 = new Dish("Pizza", 300);
            session.persist(d1);
            session.persist(d2);

            // Create tables
            Table t1 = new Table(1);
            Table t2 = new Table(2);
            t1.addDish(d1);
            t1.addDish(d2);
            t2.addDish(d2);

            session.persist(t1);
            session.persist(t2);

            session.getTransaction().commit();

            System.out.println("Saved Students, Tables, and Dishes successfully!");
        } finally {
            factory.close();
        }
    }
}