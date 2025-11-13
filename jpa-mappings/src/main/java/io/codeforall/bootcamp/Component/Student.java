package io.codeforall.bootcamp.Component;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "student")
public class Student {

    @Id
    private Integer id;
    private String name;

    @Embedded
    private Address address;

    public int getId(Student student){
        return id.intValue();
    }

    public void setId(int id){
        this.id = id;
    }


    public void setName(String name){
        this.name = name;
    }
    public String getName(Student student){
        return name;
    }

    public void setAddress(Address address){
        this.address = address;
    }
}