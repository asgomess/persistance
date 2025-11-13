package io.codeforall.bootcamp.MappedSuperclass;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "account")
public class Account extends AbstractModel {
    private Double balance;

    @Id
    private int id;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setBalance(Double balance){
        this.balance = balance;
    }

    public Double getBalance(){
        return balance;
    }
}
