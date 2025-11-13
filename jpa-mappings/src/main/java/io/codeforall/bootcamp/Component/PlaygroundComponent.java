package io.codeforall.bootcamp.Component;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.RollbackException;

public class PlaygroundComponent {

    public static void main(String[] args) {


    EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-component");
    EntityManager em = emf.createEntityManager();


    Address address = new Address();
    Student student = new Student();

    try {

        em.getTransaction().begin();
        address.setStreet("Alagoas");
        address.setCity("Goiania");
        address.setZipcode("3510-204");
        student.setAddress(address);
        student.setName("Joao Maria");
        student.setId(2);
        em.persist(student);
        em.getTransaction().commit();


    }catch(RollbackException e){
        em.getTransaction().rollback();
        e.printStackTrace();
    }
}


}
