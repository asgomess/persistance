package io.codeforall.bootcamp.MappedSuperclass;


import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.RollbackException;
import java.util.Date;

public class PlaygroundMapped {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-mapped");
        EntityManager em = emf.createEntityManager();
        EntityManager emAccount = emf.createEntityManager();
        Customer customer = new Customer();
        Account account= new Account();

        try {

            em.getTransaction().begin();

            customer.setId(1);
            customer.setName("Maria joão");
            customer.setVersion(1);
            customer.setCreationTime(new Date(System.currentTimeMillis()));
            customer.setUpdateTime(new Date(System.currentTimeMillis()));

            em.persist(customer);
            em.getTransaction().commit();


        }catch(RollbackException e){
            em.getTransaction().rollback();
            e.printStackTrace();
        }

        try{
            emAccount.getTransaction().begin();

            account.setId(1);
            account.setVersion(1);
            account.setCreationTime(new Date(System.currentTimeMillis()));
            account.setUpdateTime(new Date(System.currentTimeMillis()));
            account.setBalance(124055.00);

            emAccount.persist(account);
            emAccount.getTransaction().commit();



        }catch (RollbackException eAcc ){
            emAccount.getTransaction().rollback();
            eAcc.printStackTrace();
        }

    }
}



//DEVE SE FAZER COM BASE NUMA DAS ESTRATÉGIAS
