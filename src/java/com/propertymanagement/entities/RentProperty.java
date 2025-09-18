package com.propertymanagement.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.NamedQuery;


/**
 *
 * @author Sagar
 */
@Entity
@NamedQuery(name = "findAllRent", query = "SELECT r FROM Rent r")
@NamedQuery(name = "searchByRentId", query = "SELECT r FROM Rent r WHERE r.id = :Id")
public class RentProperty extends Property{
    //attribute
    private float rent;
    private boolean furnish;
    
    //constructor
    public RentProperty(){
        
    }

    public RentProperty(float rent, boolean furnish){
        this.rent = rent;
        this.furnish = furnish;
    }
    
    public float getRent(){
        return rent;
    }
    
    public void setRent(int rent){
        this.rent = rent;
    }
    
    public boolean getFurnish(){
        return furnish;
    }
    
    public void setFurnish(boolean furnish){
        this.furnish = furnish;
    }

    
}
