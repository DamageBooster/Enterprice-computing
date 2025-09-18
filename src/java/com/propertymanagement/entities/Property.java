package com.propertymanagement.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.NamedQuery;


/**
 *
 * @author Sagar
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Property{
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String type;
    private int streetNumber;
    private String streetName;
    private String city;
    private int postcode;
    private String country;
    @Column(length = 2000)
    private String description;
    private int bedroom;
    private int bathroom;
    
    
    //constructor
    public Property(){
    }
    
    public Property(String type, int streetNumber, String streetName, String city, int postcode, 
            String country, String description, int bedroom, int bathroom){
        this.type = type;
        this.streetNumber = streetNumber;
        this.streetName = streetName;
        this.city = city;
        this.postcode = postcode;
        this.country = country;
        this.description = description;
        this.bedroom = bedroom;
        this.bathroom = bathroom;
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    public int getStreetNumber() {
        return streetNumber;
    }

    public void setStreetNumber(int streetNumber ) {
        this.streetNumber = streetNumber;
    }
    
    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }
    
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
    
    public int getPostcode() {
        return postcode;
    }

    public void setPostcode(int postcode ) {
        this.postcode = postcode;
    }
    
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
    
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    public int getBedroom() {
        return bedroom;
    }

    public void setBedroom(int bedroom) {
        this.bedroom = bedroom;
    }
    
    public int getBathroom() {
        return bathroom;
    }

    public void setBathroom(int bathroom) {
        this.bathroom = bathroom;
    }
}
