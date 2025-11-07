package ir.intellij.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Connection {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("authentication");

    private Connection(){}

    public static EntityManager getConnection(){
        return emf.createEntityManager();
    }
}


//public class Connection {
//    private static final EntityManagerFactory emf =
//            Persistence.createEntityManagerFactory("cinema_system");
//
//    private Connection(){}
//
//    public static EntityManager getConnection(){
//        return emf.createEntityManager();d
//    }
//}