package io.codeforall.bootcamp.Entity;

import io.codeforall.bootcamp.Component.Address;
import io.codeforall.bootcamp.Component.Student;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.RollbackException;

public class PlaygroundEntity {

    public static void main(String[] args) {


        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-entity");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Customer customer = new Customer();
        customer.setId(00001);
        customer.setFirstName("Andrew");
        customer.setLastName("Gomes");
        customer.setEmail("asg@hotmail.com");
        customer.setPhone("939393939");
        customer.setPhotoURL("resources/resources1/resourcesPhoto");

        em.persist(customer);
        em.getTransaction().commit();

       em.close();
       emf.close();


    }
}
