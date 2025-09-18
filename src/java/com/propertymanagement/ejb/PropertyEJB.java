package com.propertymanagement.ejb;

import com.propertymanagement.entities.RentProperty;
import com.propertymanagement.entities.SaleProperty;
import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;

/**
 *
 * @author Sagar
 */
@Stateless
@LocalBean
public class PropertyEJB {
    //Attributes             
    @PersistenceContext(unitName = "PMSDBPU")
    private EntityManager em;

    //Public methods           
    public List<RentProperty> findRentProperty() {
        Query query = em.createNamedQuery("findAllRent");
        return query.getResultList();
    }
    
    public RentProperty createRent(RentProperty rent) {
        em.persist(rent);
        return rent;
    }
    
    public RentProperty searchRentById(Long id) {
        return em.createNamedQuery("searchByRentId", RentProperty.class)
             .setParameter("id", id)
             .getSingleResult();
    }
    
    //Public methods           
    public List<SaleProperty> findSaleProperty() {
        Query query = em.createNamedQuery("findAllRent");
        return query.getResultList();
    }
    
    public SaleProperty createSale(SaleProperty sale) {
        em.persist(sale);
        return sale;
    }
    
    public SaleProperty searchSaleById(Long id) {
        return em.createNamedQuery("searchBySaleId", SaleProperty.class)
             .setParameter("id", id)
             .getSingleResult();
    }
}
