package com.propertymanagement.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import java.util.Date;

/**
 *
 * @author Sagar
 */
@Entity
@NamedQuery(name = "Allocation.search", query = "SELECT a FROM Allocation a WHERE a.id = :id")
@NamedQuery(name = "findAllAllocations", query = "SELECT a FROM Allocation a")
public class Allocation{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "property_id")
    private Property property;
    private Date creation;
    
    public Allocation(){
        
    }
    
    public Allocation(PropertyManager manager, Property property, Date creation ){
        this.property = property;
        this.creation = creation;
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public Property getProperty(){
        return property;
    }
    
    public void setProperty(Property property){
        this.property = property;
    }
    
    public Date getCreation(){
        return creation;
    }
    
    public void setCreation(Date creation){
        this.creation = creation;
    }
  
}
