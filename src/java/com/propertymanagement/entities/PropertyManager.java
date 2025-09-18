package com.propertymanagement.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Sagar
 */
@Entity
@NamedQuery(name = "findAllManager", query = "SELECT m FROM Manager m")
@NamedQuery(name = "PropertyManager.findByName", 
                query = "SELECT pm FROM PropertyManager pm WHERE LOWER(pm.firstName) "
                        + "LIKE LOWER(:firstName) AND LOWER(pm.lastName) LIKE LOWER(:lastName)")
public class PropertyManager{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String firstname;
    private String lastname;
    private int phone;
    private int mobile;
    private String email;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "manager_id")
    private List<Allocation> allocations = new ArrayList<>();
    
    public PropertyManager(){
        
    }
    
    public PropertyManager(String firstname, String lastname, int phone, int mobile, String email, List<Allocation> allocations){
        this.firstname = firstname;
        this.lastname = lastname;
        this.phone = phone;
        this.mobile = mobile;
        this.email = email; 
        this.allocations = allocations;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
    
    public int getPhone(){
        return phone;
    }
    
    public void setPhone(int phone){
        this.phone = phone;
    }
    
    public int getMobile(){
        return mobile;
    }
    
    public void setMobile(int mobile){
        this.mobile = mobile;
    }

    public String getEmail(){
        return email;
    }
    
    public void setEmail(String Email){
        this.email = Email;
    }
    
    public List<Allocation> getAllocations(){
        return allocations;
    }
    
    public void setAllocations(List<Allocation> allocations){
        this.allocations = allocations;
    }
    
    public void addAllocation(Allocation allocation) {
        allocations.add(allocation);
    }

    public void removeAllocation(Allocation allocation) {
        allocations.remove(allocation);
    }
    
}
