package com.propertymanagement.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import java.util.Date;

/**
 *
 * @author Sagar
 */
@Entity
@NamedQuery(name = "findAllUser", query = "SELECT u FROM User u")
@NamedQuery(name = "findUserName", query = "SELECT u FROM User u WHERE u.username = :username")
@NamedQuery(name = "findUserByEmail", query = "SELECT u FROM User u WHERE u.email = :email")
public class User{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String email;
    private String firstname;
    private String lastname;
    private String password;
    private Date timestamp;
    @Column(nullable = false)
    private String username;
    

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail(){
        return email;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
    
    public String getFirstname(){
        return firstname;
    }
    
    public void setFirstname(String firstname){
        this.firstname = firstname;
    }
    
    public String getLastname(){
        return lastname;
    }
    
    public void setLastname(String lastname){
        this.lastname = lastname;
    }
    
    public String getPassword(){
        return password;
    }
    
    public void setPassword(String password){
        this.password = password;
    }
    
    public Date getTimestamp(){
        return timestamp;
    }
    
    public void setTimestamp(Date timestamp){
        this.timestamp = timestamp ;
    }
    
    public String getUsername(){
        return username;
    }
    
    public void setUsername(String username){
        this.username = username;
    }   
}
