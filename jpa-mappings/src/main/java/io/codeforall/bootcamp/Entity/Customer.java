package io.codeforall.bootcamp.Entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="customer")
public class Customer {

        @Id
        private Integer id;
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        private String photoURL;

        // getters and setters for all properties

    ///////SETS//////
    public void setId(int id){
        this.id = id;
    }
    public void setFirstName(String firstName){
        this.firstName =  firstName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }
    public void setPhotoURL(String photoURL){
        this.photoURL = photoURL;
    }

    /// /////GETS


    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return phone;
    }
    public String getPhotoURL(){
        return photoURL;
    }
}

