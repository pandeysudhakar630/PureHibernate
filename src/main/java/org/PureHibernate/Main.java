package org.PureHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {

//        Students s = new Students();
////        s.setId(2);     // the id will be created automatically by the hibernate so no need to write this because persist() function is used only for creating the new value so instead of using persist() we can use merge() it will be used for the existing object if exists or it will create a new object
//        s.setName("Noor");
//        s.setTech("React");

        SessionFactory factory = new Configuration()
//                .addAnnotatedClass(org.PureHibernate.Students.class)   // either we can write the clas name here or in the xml file and that is the professional way to write that
                .configure()
                .buildSessionFactory();
        Session session = factory.openSession();

//        Transaction tx = session.beginTransaction();
//        session.persist(s);             // for adding a object or a row in the database or we can use merge() function as well
//        tx.commit();

//        Students s1 = session.get(Students.class, 1);    // for fetching the details of the user from the database
//        System.out.println(s1);


//        Transaction tx = session.beginTransaction();
//        Students s2 = session.get(Students.class, 4);
//        session.delete(s2);      // this is used to delete a row in the database and we can't use delete without transactions
//        tx.commit();



        session.close();
        factory.close();


    }
}