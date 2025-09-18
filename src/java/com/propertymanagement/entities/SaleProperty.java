package com.propertymanagement.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.NamedQuery;


/**
 *
 * @author Sagar
 */
@Entity
@NamedQuery(name = "findAllSale", query = "SELECT s FROM Sale s")
@NamedQuery(name = "searchBySaleId", query = "SELECT s FROM Rent s WHERE s.id = :Id")
public class SaleProperty extends Property{
    //attribute
    private float price;

    //constructor
    public SaleProperty(){
        
    }
    
    public SaleProperty(float price){
        this.price = price;
    }
    
    public float getPrice(){
        return price;
    }
    
    public void setPrice(float price){
        this.price = price;
    }

    
}
