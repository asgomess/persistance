package io.codeforall.bootcamp.MappedSuperclass;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Version;
import java.util.Date;

public abstract class AbstractModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Version
    private Integer version;

    @CreationTimestamp
    private Date creationTime;

    @UpdateTimestamp
    private Date updateTime;

    public void setId(int id){
    this.id = id;
    }

    public void setVersion(int version){
        this.version=version;
    }

    public void setCreationTime(Date creationTime){
        this.creationTime = creationTime;
    }
    public void setUpdateTime(Date date){
        this.updateTime = updateTime ;
    }

    public int getId(){
        return id;
    }

    public int getVersion(){
        return version;
    }
    public Date getCreationTime(){
        return creationTime;
    }
    public Date getUpdateTime(){
        return updateTime;
    }
}